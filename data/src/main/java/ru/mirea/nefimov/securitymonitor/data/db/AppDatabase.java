package ru.mirea.nefimov.securitymonitor.data.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import ru.mirea.nefimov.securitymonitor.data.db.dao.IncidentDao;
import ru.mirea.nefimov.securitymonitor.data.db.entity.IncidentEntity;

@Database(entities = {IncidentEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract IncidentDao incidentDao();
}
