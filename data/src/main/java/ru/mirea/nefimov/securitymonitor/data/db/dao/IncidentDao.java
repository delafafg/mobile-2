package ru.mirea.nefimov.securitymonitor.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import ru.mirea.nefimov.securitymonitor.data.db.entity.IncidentEntity;

@Dao
public interface IncidentDao {
    @Query("SELECT * FROM incidents ORDER BY eventTime DESC")
    LiveData<List<IncidentEntity>> observeAll();

    @Query("SELECT * FROM incidents WHERE id = :incidentId LIMIT 1")
    IncidentEntity getById(String incidentId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<IncidentEntity> items);

    @Query("DELETE FROM incidents")
    void clearAll();
}
