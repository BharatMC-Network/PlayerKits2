const { ForumCategory } = require('./bmc/backend/models');
const { Sequelize } = require('sequelize');

async function listCategories() {
    const categories = await ForumCategory.findAll({
        attributes: ['id', 'name', 'slug']
    });
    console.log(JSON.stringify(categories, null, 2));
}

listCategories().catch(console.error);
