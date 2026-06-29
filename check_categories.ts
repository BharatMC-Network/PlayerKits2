import { ForumCategory } from './bmc/backend/models';

async function check() {
    try {
        const categories = await ForumCategory.findAll();
        console.log(categories.map((c: any) => ({id: c.id, name: c.name, isActive: c.isActive})));
    } catch (err) {
        console.error(err);
    }
    process.exit(0);
}

check();
