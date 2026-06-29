const https = require('https');

https.get('https://spark.lucko.me/download?id=6uwBHzzoOG', (res) => {
    let data = [];
    res.on('data', (chunk) => data.push(chunk));
    res.on('end', () => {
        const buffer = Buffer.concat(data);
        console.log("Headers:", res.headers);
        console.log("Data snippet:", buffer.toString('utf8', 0, 200));
    });
});
