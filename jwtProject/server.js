require('dotenv').config();
const express = require('express');
const Redis = require('ioredis');

const app = express();
app.use(express.json());

// Redis Client Setup
const redis = new Redis(process.env.REDIS_URL);

redis.on('connect', () => {
    console.log('Redis Connected (Node.js)');
});

redis.on('error', (err) => {
    console.error('Redis connection error:', err);
});

// JSON Format Consistency for saving Session/Token
app.post('/set-session', async (req, res) => {
    // Expecting body: { "sessionId": "user123", "data": { "token": "abc", "role": "admin" } }
    const { sessionId, data } = req.body;
    try {
        // Saving as JSON string
        await redis.set(sessionId, JSON.stringify(data));
        res.json({ message: 'Session saved successfully to Redis.' });
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

app.get('/get-session/:sessionId', async (req, res) => {
    try {
        const data = await redis.get(req.params.sessionId);
        if (data) {
            res.json(JSON.parse(data));
        } else {
            res.status(404).json({ message: 'Session not found' });
        }
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
    console.log(`Node.js Server running on port ${PORT}`);
});
