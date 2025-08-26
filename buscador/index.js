const { Client } = require('@elastic/elasticsearch');
const fs = require('fs');
const path = require('path');

const client = new Client({
  node: 'https://localhost:9200',
  auth: {
    username: 'elastic',
    password: '8Rio=EimIHpan6tkGdw1'
  },
  tls: {
    ca: fs.readFileSync(path.join(__dirname, 'certs', 'http_ca.crt')),
    rejectUnauthorized: true
  }
});

// 🧪 Probar conexión
async function probarConexion() {
  try {
    const info = await client.info();
    console.log('✅ Conectado a Elasticsearch:', info.version.number);
  } catch (error) {
    console.error('❌ Error de conexión:', error);
  }
}

// 🧱 Crear índice si no existe
async function crearIndiceSiNoExiste(nombre) {
  try {
    const existe = await client.indices.exists({ index: nombre });
    if (!existe) {
      await client.indices.create({
        index: nombre,
        mappings: {
          properties: {
            titulo: { type: 'text' },
            descripcion: { type: 'text' },
            fecha: { type: 'date' }
          }
        }
      });
      console.log(`📦 Índice "${nombre}" creado`);
    } else {
      console.log(`ℹ️ Índice "${nombre}" ya existe`);
    }
  } catch (error) {
    console.error('❌ Error al crear índice:', error);
  }
}

// 🧼 Eliminar duplicados antes de indexar
async function eliminarDuplicados() {
  try {
    const respuesta = await client.deleteByQuery({
      index: 'buscador',
      query: {
        bool: {
          must: [
            { match: { titulo: 'Guía de Elasticsearch' } },
            { match: { descripcion: 'Cómo configurar un microservicio con búsqueda' } }
          ]
        }
      }
    });
    console.log(`🧹 Documentos duplicados eliminados: ${respuesta.deleted}`);
  } catch (error) {
    console.error('❌ Error al eliminar duplicados:', error);
  }
}

// 📝 Indexar documento
async function indexarDocumento() {
  try {
    const respuesta = await client.index({
      index: 'buscador',
      id: 'guia-elasticsearch', // 🔐 ID fijo para evitar duplicados
      document: {
        titulo: 'Guía de Elasticsearch',
        descripcion: 'Cómo configurar un microservicio con búsqueda',
        fecha: '2025-08-22'
      }
    });

    await client.indices.refresh({ index: 'buscador' });

    console.log('📄 Documento indexado:', respuesta);
  } catch (error) {
    console.error('❌ Error al indexar:', error);
  }
}

// 🔍 Buscar documentos
async function buscarDocumentos() {
  try {
    const resultado = await client.search({
      index: 'buscador',
      query: {
        match: { descripcion: 'microservicio' }
      }
    });

    console.log('🔍 Resultados encontrados:');
    resultado.hits.hits.forEach((hit, i) => {
      console.log(`📘 ${i + 1}. ${hit._source.titulo} - ${hit._source.descripcion}`);
    });
  } catch (error) {
    console.error('❌ Error al buscar:', error);
  }
}

// 🚀 Flujo principal
async function ejecutar() {
  await probarConexion();
  await crearIndiceSiNoExiste('buscador');
  await eliminarDuplicados(); // 🧼 Limpieza antes de indexar
  await indexarDocumento();
  await buscarDocumentos();
}

ejecutar();