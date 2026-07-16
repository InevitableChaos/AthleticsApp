package com.athleticsapp.user;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Admin extends User {
    private UUID userId;
    private List<UUID> tournamentIds;
    private UUID id;

    public Admin(UUID userId) {
        this.id = UUID.randomUUID();
        this.userId = userId;
        this.tournamentIds = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public List<UUID> getTournamentIds() {
        return tournamentIds;
    }

    public void setTournamentId(UUID tournamentId) {
        this.tournamentIds.add(tournamentId);
    }

    public void setTournamentId(List<UUID> tournamentIds) {
        this.tournamentIds.addAll(tournamentIds);
    }

    public boolean removeAdminFromTournament(UUID tournamentId) {
        tournamentIds.remove(tournamentId);
        return true;
    }

}
