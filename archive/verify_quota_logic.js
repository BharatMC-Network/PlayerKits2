
function getPeriodDateRange(now, frequency = 'weekly') {
    const start = new Date(Date.UTC(now.getUTCFullYear(), now.getUTCMonth(), now.getUTCDate(), 0, 0, 0, 0));

    if (frequency === 'daily') {
        // start is already at 00:00:00 UTC
    } else if (frequency === 'monthly') {
        start.setUTCDate(1);
    } else if (frequency === 'biweekly') {
        const day = (start.getUTCDay() + 6) % 7;
        start.setUTCDate(start.getUTCDate() - day);
        const yearStart = new Date(Date.UTC(start.getUTCFullYear(), 0, 1));
        const weekNo = Math.ceil((((start.getTime() - yearStart.getTime()) / 86400000) + 1) / 7);
        if (weekNo % 2 === 0) start.setUTCDate(start.getUTCDate() - 7);
    } else { // weekly
        const day = (start.getUTCDay() + 6) % 7;
        start.setUTCDate(start.getUTCDate() - day);
    }
    return { start, end: now };
}

// Test cases
const tests = [
    { name: 'Monday Weekly', date: new Date('2026-11-16T12:00:00Z'), freq: 'weekly', expectedDay: 16 }, // Should be Nov 16 (Mon)
    { name: 'Tuesday Weekly', date: new Date('2026-11-17T12:00:00Z'), freq: 'weekly', expectedDay: 16 }, // Should be Nov 16
    { name: 'Monthly', date: new Date('2026-11-17T12:00:00Z'), freq: 'monthly', expectedDay: 1 }, // Nov 1
];

tests.forEach(t => {
    const res = getPeriodDateRange(t.date, t.freq);
    console.log(`${t.name}: ${res.start.toISOString()} (Expected day ${t.expectedDay})`);
});
