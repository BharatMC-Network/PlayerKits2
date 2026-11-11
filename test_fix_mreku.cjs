const connectionManager = require('/var/www/bharatmc-backend/backend/services/ConnectionManagerService').default;
const LuckPermsService = require('/var/www/bharatmc-backend/backend/services/luckPermsService').default;

async function testFix() {
  await connectionManager.initialize();

  console.log('--- TEST 1: Resolve player .MrEku6406 ---');
  const resolved = await LuckPermsService.resolvePlayerRecord('.MrEku6406');
  console.log('Resolved record:', resolved);

  console.log('--- TEST 2: Inspect player .MrEku6406 ---');
  const inspect = await LuckPermsService.inspectPlayer('.MrEku6406');
  console.log('Player details:', inspect?.player);
  console.log('Parent groups:', inspect?.parentGroups);

  console.log('--- TEST 3: Grant mythic to .MrEku6406 to fix his missing rank ---');
  if (resolved) {
    const granted = await LuckPermsService.grantDirectPermission(
      'user',
      resolved.uuid,
      'group.mythic',
      'Web: Admin Auto-Fix',
      '[Fix Order #126] Granted group.mythic',
      true,
      'global',
      false
    );
    console.log('Grant result:', granted);
  }

  const afterInspect = await LuckPermsService.inspectPlayer('.MrEku6406');
  console.log('Updated parent groups for .MrEku6406:', afterInspect?.parentGroups);
}

testFix().catch(console.error).finally(() => process.exit(0));

