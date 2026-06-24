package net.bharatmc.pvp.party;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Party {
    
    private final UUID leader;
    private final Set<UUID> members;

    public Party(UUID leader) {
        this.leader = leader;
        this.members = new HashSet<>();
        this.members.add(leader);
    }

    public UUID getLeader() {
        return leader;
    }

    public Set<UUID> getMembers() {
        return members;
    }

    public void addMember(UUID uuid) {
        members.add(uuid);
    }

    public void removeMember(UUID uuid) {
        members.remove(uuid);
    }
}
