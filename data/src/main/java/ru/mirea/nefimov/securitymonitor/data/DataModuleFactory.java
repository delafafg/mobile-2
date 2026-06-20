package ru.mirea.nefimov.securitymonitor.data;

import android.content.Context;

import androidx.room.Room;

import ru.mirea.nefimov.securitymonitor.data.db.AppDatabase;
import ru.mirea.nefimov.securitymonitor.data.mapper.IncidentMapper;
import ru.mirea.nefimov.securitymonitor.data.prefs.SessionStorage;
import ru.mirea.nefimov.securitymonitor.data.remote.RetrofitFactory;
import ru.mirea.nefimov.securitymonitor.data.repository.AuthRepositoryImpl;
import ru.mirea.nefimov.securitymonitor.data.repository.IncidentRepositoryImpl;
import ru.mirea.nefimov.securitymonitor.data.source.MockIncidentSource;
import ru.mirea.nefimov.securitymonitor.domain.repository.AuthRepository;
import ru.mirea.nefimov.securitymonitor.domain.repository.IncidentRepository;

public class DataModuleFactory {
    private static final String DB_NAME = "security_monitor.db";

    private DataModuleFactory() {
    }

    public static AuthRepository createAuthRepository(Context context) {
        SessionStorage sessionStorage = new SessionStorage(context.getApplicationContext());
        return new AuthRepositoryImpl(sessionStorage);
    }

    public static IncidentRepository createIncidentRepository(Context context, String baseUrl) {
        AppDatabase database = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        DB_NAME
                )
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build();

        return new IncidentRepositoryImpl(
                database.incidentDao(),
                RetrofitFactory.createIncidentApiService(baseUrl),
                new IncidentMapper(),
                new MockIncidentSource()
        );
    }
}
