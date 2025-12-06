package com.balancetech.watermeterinvoice.data.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.balancetech.watermeterinvoice.data.dao.ApartmentDao;
import com.balancetech.watermeterinvoice.data.dao.ApartmentDao_Impl;
import com.balancetech.watermeterinvoice.data.dao.InvoiceDao;
import com.balancetech.watermeterinvoice.data.dao.InvoiceDao_Impl;
import com.balancetech.watermeterinvoice.data.dao.MeterReadingDao;
import com.balancetech.watermeterinvoice.data.dao.MeterReadingDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ApartmentDao _apartmentDao;

  private volatile MeterReadingDao _meterReadingDao;

  private volatile InvoiceDao _invoiceDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `apartments` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `apartmentNumber` TEXT NOT NULL, `floorNumber` INTEGER NOT NULL, `blockNumber` TEXT, `ownerName` TEXT, `phone` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `meter_readings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `apartmentId` INTEGER NOT NULL, `previousReading` REAL NOT NULL, `newReading` REAL NOT NULL, `unitPrice` REAL NOT NULL, `consumedAmount` REAL NOT NULL, `totalAmount` REAL NOT NULL, `readingDate` INTEGER NOT NULL, `period` TEXT NOT NULL, `notes` TEXT, FOREIGN KEY(`apartmentId`) REFERENCES `apartments`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_meter_readings_apartmentId` ON `meter_readings` (`apartmentId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `invoices` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `apartmentId` INTEGER NOT NULL, `meterReadingId` INTEGER NOT NULL, `period` TEXT NOT NULL, `amount` REAL NOT NULL, `paymentStatus` INTEGER NOT NULL, `paymentDate` INTEGER, `creationDate` INTEGER NOT NULL, FOREIGN KEY(`apartmentId`) REFERENCES `apartments`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`meterReadingId`) REFERENCES `meter_readings`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_invoices_apartmentId` ON `invoices` (`apartmentId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_invoices_meterReadingId` ON `invoices` (`meterReadingId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '493c322183e1a3b417dbfdc4ff7b8cb0')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `apartments`");
        db.execSQL("DROP TABLE IF EXISTS `meter_readings`");
        db.execSQL("DROP TABLE IF EXISTS `invoices`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsApartments = new HashMap<String, TableInfo.Column>(6);
        _columnsApartments.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApartments.put("apartmentNumber", new TableInfo.Column("apartmentNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApartments.put("floorNumber", new TableInfo.Column("floorNumber", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApartments.put("blockNumber", new TableInfo.Column("blockNumber", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApartments.put("ownerName", new TableInfo.Column("ownerName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApartments.put("phone", new TableInfo.Column("phone", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysApartments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesApartments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoApartments = new TableInfo("apartments", _columnsApartments, _foreignKeysApartments, _indicesApartments);
        final TableInfo _existingApartments = TableInfo.read(db, "apartments");
        if (!_infoApartments.equals(_existingApartments)) {
          return new RoomOpenHelper.ValidationResult(false, "apartments(com.balancetech.watermeterinvoice.data.entity.Apartment).\n"
                  + " Expected:\n" + _infoApartments + "\n"
                  + " Found:\n" + _existingApartments);
        }
        final HashMap<String, TableInfo.Column> _columnsMeterReadings = new HashMap<String, TableInfo.Column>(10);
        _columnsMeterReadings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("apartmentId", new TableInfo.Column("apartmentId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("previousReading", new TableInfo.Column("previousReading", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("newReading", new TableInfo.Column("newReading", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("unitPrice", new TableInfo.Column("unitPrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("consumedAmount", new TableInfo.Column("consumedAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("totalAmount", new TableInfo.Column("totalAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("readingDate", new TableInfo.Column("readingDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("period", new TableInfo.Column("period", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMeterReadings.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMeterReadings = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysMeterReadings.add(new TableInfo.ForeignKey("apartments", "CASCADE", "NO ACTION", Arrays.asList("apartmentId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesMeterReadings = new HashSet<TableInfo.Index>(1);
        _indicesMeterReadings.add(new TableInfo.Index("index_meter_readings_apartmentId", false, Arrays.asList("apartmentId"), Arrays.asList("ASC")));
        final TableInfo _infoMeterReadings = new TableInfo("meter_readings", _columnsMeterReadings, _foreignKeysMeterReadings, _indicesMeterReadings);
        final TableInfo _existingMeterReadings = TableInfo.read(db, "meter_readings");
        if (!_infoMeterReadings.equals(_existingMeterReadings)) {
          return new RoomOpenHelper.ValidationResult(false, "meter_readings(com.balancetech.watermeterinvoice.data.entity.MeterReading).\n"
                  + " Expected:\n" + _infoMeterReadings + "\n"
                  + " Found:\n" + _existingMeterReadings);
        }
        final HashMap<String, TableInfo.Column> _columnsInvoices = new HashMap<String, TableInfo.Column>(8);
        _columnsInvoices.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("apartmentId", new TableInfo.Column("apartmentId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("meterReadingId", new TableInfo.Column("meterReadingId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("period", new TableInfo.Column("period", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("paymentStatus", new TableInfo.Column("paymentStatus", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("paymentDate", new TableInfo.Column("paymentDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInvoices.put("creationDate", new TableInfo.Column("creationDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysInvoices = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysInvoices.add(new TableInfo.ForeignKey("apartments", "CASCADE", "NO ACTION", Arrays.asList("apartmentId"), Arrays.asList("id")));
        _foreignKeysInvoices.add(new TableInfo.ForeignKey("meter_readings", "CASCADE", "NO ACTION", Arrays.asList("meterReadingId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesInvoices = new HashSet<TableInfo.Index>(2);
        _indicesInvoices.add(new TableInfo.Index("index_invoices_apartmentId", false, Arrays.asList("apartmentId"), Arrays.asList("ASC")));
        _indicesInvoices.add(new TableInfo.Index("index_invoices_meterReadingId", false, Arrays.asList("meterReadingId"), Arrays.asList("ASC")));
        final TableInfo _infoInvoices = new TableInfo("invoices", _columnsInvoices, _foreignKeysInvoices, _indicesInvoices);
        final TableInfo _existingInvoices = TableInfo.read(db, "invoices");
        if (!_infoInvoices.equals(_existingInvoices)) {
          return new RoomOpenHelper.ValidationResult(false, "invoices(com.balancetech.watermeterinvoice.data.entity.Invoice).\n"
                  + " Expected:\n" + _infoInvoices + "\n"
                  + " Found:\n" + _existingInvoices);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "493c322183e1a3b417dbfdc4ff7b8cb0", "15de11042eb303c5feddf6f77153a3e0");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "apartments","meter_readings","invoices");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `apartments`");
      _db.execSQL("DELETE FROM `meter_readings`");
      _db.execSQL("DELETE FROM `invoices`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ApartmentDao.class, ApartmentDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MeterReadingDao.class, MeterReadingDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(InvoiceDao.class, InvoiceDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ApartmentDao apartmentDao() {
    if (_apartmentDao != null) {
      return _apartmentDao;
    } else {
      synchronized(this) {
        if(_apartmentDao == null) {
          _apartmentDao = new ApartmentDao_Impl(this);
        }
        return _apartmentDao;
      }
    }
  }

  @Override
  public MeterReadingDao meterReadingDao() {
    if (_meterReadingDao != null) {
      return _meterReadingDao;
    } else {
      synchronized(this) {
        if(_meterReadingDao == null) {
          _meterReadingDao = new MeterReadingDao_Impl(this);
        }
        return _meterReadingDao;
      }
    }
  }

  @Override
  public InvoiceDao invoiceDao() {
    if (_invoiceDao != null) {
      return _invoiceDao;
    } else {
      synchronized(this) {
        if(_invoiceDao == null) {
          _invoiceDao = new InvoiceDao_Impl(this);
        }
        return _invoiceDao;
      }
    }
  }
}
