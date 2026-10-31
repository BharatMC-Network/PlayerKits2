const axios = require('./bmc/backend/node_modules/axios');

async function testSend() {
    try {
        const res = await axios.post('http://127.0.0.1:5000/social/message', {
            sender_uuid: "7895b490-318f-43db-9f1c-5e7d9d786558",
            sender_name: "RoizPlayz",
            receiver_uuid: "dbfb788c-e78a-343f-ba34-9f3db55129c0",
            receiver_name: "brdShado",
            web_payload: { ciphertext: "dGVzdA==", iv: "AAAAAAAAAAAAAAAA", auth_tag: "AAAAAAAAAAAAAAAA" },
            game_payload: { ciphertext: "dGVzdA==", iv: "AAAAAAAAAAAAAAAA", auth_tag: "AAAAAAAAAAAAAAAA" },
            context: { server: "Web", timestamp: Date.now() }
        }, {
            headers: {
                'x-api-key': 'd8f9a2b4-e6c1-47a8-9b3e-1f5a7c2d9e4b' // check valid plugin key or jwt
            }
        });
        console.log("SEND RES:", res.data);
    } catch (e) {
        console.error("SEND ERR:", e.response ? e.response.data : e.message);
    }
}
testSend();

