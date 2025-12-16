# ShedLock Setup

If you use ShedLock with the JDBC template provider you need a table to store lock records. Example SQL (Oracle-compatible):

```sql
CREATE TABLE shedlock (
    name VARCHAR2(64) NOT NULL,
    lock_until TIMESTAMP,
    locked_at TIMESTAMP,
    locked_by VARCHAR2(255),
    PRIMARY KEY (name)
);
```

You can run this script against the application's datasource before starting multiple instances. Alternatively, ShedLock can create records automatically but the table must exist.

Usage notes:

- The `ShedLockConfig` class registers a `LockProvider` bean using the application's `DataSource`.
- Annotate scheduled methods with `@SchedulerLock(name = "...")` to make them cluster-safe.
- Adjust `lockAtMostFor`/`lockAtLeastFor` durations to match expected task runtime.
- The `JdbcTemplateLockProvider` uses the `shedlock` table by default.

Running the application:

1. Ensure the `shedlock` table exists in the database.
2. Start the application normally; scheduled tasks annotated with `@SchedulerLock` will acquire locks when executed.

Notes about cron expressions used in `ScheduledTasks.java`:

- Hourly: `0 0 * * * *` (every hour at minute 0)
- Daily at 2pm: `0 0 14 * * *`
- Weekly (Sunday): `0 0 0 * * SUN` (midnight)
- Weekly (Saturday): `0 0 0 * * SAT` (midnight)
