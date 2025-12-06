package com.balancetech.watermeterinvoice.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.balancetech.watermeterinvoice.data.entity.MeterReading;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class MeterReadingDao_Impl implements MeterReadingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MeterReading> __insertionAdapterOfMeterReading;

  private final EntityDeletionOrUpdateAdapter<MeterReading> __deletionAdapterOfMeterReading;

  private final EntityDeletionOrUpdateAdapter<MeterReading> __updateAdapterOfMeterReading;

  public MeterReadingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMeterReading = new EntityInsertionAdapter<MeterReading>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `meter_readings` (`id`,`apartmentId`,`previousReading`,`newReading`,`unitPrice`,`consumedAmount`,`totalAmount`,`readingDate`,`period`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeterReading entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getApartmentId());
        statement.bindDouble(3, entity.getPreviousReading());
        statement.bindDouble(4, entity.getNewReading());
        statement.bindDouble(5, entity.getUnitPrice());
        statement.bindDouble(6, entity.getConsumedAmount());
        statement.bindDouble(7, entity.getTotalAmount());
        statement.bindLong(8, entity.getReadingDate());
        if (entity.getPeriod() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getPeriod());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getNotes());
        }
      }
    };
    this.__deletionAdapterOfMeterReading = new EntityDeletionOrUpdateAdapter<MeterReading>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `meter_readings` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeterReading entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfMeterReading = new EntityDeletionOrUpdateAdapter<MeterReading>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `meter_readings` SET `id` = ?,`apartmentId` = ?,`previousReading` = ?,`newReading` = ?,`unitPrice` = ?,`consumedAmount` = ?,`totalAmount` = ?,`readingDate` = ?,`period` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeterReading entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getApartmentId());
        statement.bindDouble(3, entity.getPreviousReading());
        statement.bindDouble(4, entity.getNewReading());
        statement.bindDouble(5, entity.getUnitPrice());
        statement.bindDouble(6, entity.getConsumedAmount());
        statement.bindDouble(7, entity.getTotalAmount());
        statement.bindLong(8, entity.getReadingDate());
        if (entity.getPeriod() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getPeriod());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getNotes());
        }
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insertMeterReading(final MeterReading meterReading,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMeterReading.insertAndReturnId(meterReading);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteMeterReading(final MeterReading meterReading,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfMeterReading.handle(meterReading);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMeterReading(final MeterReading meterReading,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfMeterReading.handle(meterReading);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MeterReading>> getAllMeterReadings() {
    final String _sql = "SELECT * FROM meter_readings ORDER BY readingDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"meter_readings"}, new Callable<List<MeterReading>>() {
      @Override
      @NonNull
      public List<MeterReading> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfPreviousReading = CursorUtil.getColumnIndexOrThrow(_cursor, "previousReading");
          final int _cursorIndexOfNewReading = CursorUtil.getColumnIndexOrThrow(_cursor, "newReading");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfConsumedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedAmount");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfReadingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "readingDate");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MeterReading> _result = new ArrayList<MeterReading>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeterReading _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final double _tmpPreviousReading;
            _tmpPreviousReading = _cursor.getDouble(_cursorIndexOfPreviousReading);
            final double _tmpNewReading;
            _tmpNewReading = _cursor.getDouble(_cursorIndexOfNewReading);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpConsumedAmount;
            _tmpConsumedAmount = _cursor.getDouble(_cursorIndexOfConsumedAmount);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final long _tmpReadingDate;
            _tmpReadingDate = _cursor.getLong(_cursorIndexOfReadingDate);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MeterReading(_tmpId,_tmpApartmentId,_tmpPreviousReading,_tmpNewReading,_tmpUnitPrice,_tmpConsumedAmount,_tmpTotalAmount,_tmpReadingDate,_tmpPeriod,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<MeterReading>> getMeterReadingsByApartmentId(final long apartmentId) {
    final String _sql = "SELECT * FROM meter_readings WHERE apartmentId = ? ORDER BY readingDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, apartmentId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"meter_readings"}, new Callable<List<MeterReading>>() {
      @Override
      @NonNull
      public List<MeterReading> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfPreviousReading = CursorUtil.getColumnIndexOrThrow(_cursor, "previousReading");
          final int _cursorIndexOfNewReading = CursorUtil.getColumnIndexOrThrow(_cursor, "newReading");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfConsumedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedAmount");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfReadingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "readingDate");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MeterReading> _result = new ArrayList<MeterReading>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeterReading _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final double _tmpPreviousReading;
            _tmpPreviousReading = _cursor.getDouble(_cursorIndexOfPreviousReading);
            final double _tmpNewReading;
            _tmpNewReading = _cursor.getDouble(_cursorIndexOfNewReading);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpConsumedAmount;
            _tmpConsumedAmount = _cursor.getDouble(_cursorIndexOfConsumedAmount);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final long _tmpReadingDate;
            _tmpReadingDate = _cursor.getLong(_cursorIndexOfReadingDate);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MeterReading(_tmpId,_tmpApartmentId,_tmpPreviousReading,_tmpNewReading,_tmpUnitPrice,_tmpConsumedAmount,_tmpTotalAmount,_tmpReadingDate,_tmpPeriod,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<MeterReading>> getMeterReadingsByPeriod(final String period) {
    final String _sql = "SELECT * FROM meter_readings WHERE period = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (period == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, period);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"meter_readings"}, new Callable<List<MeterReading>>() {
      @Override
      @NonNull
      public List<MeterReading> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfPreviousReading = CursorUtil.getColumnIndexOrThrow(_cursor, "previousReading");
          final int _cursorIndexOfNewReading = CursorUtil.getColumnIndexOrThrow(_cursor, "newReading");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfConsumedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedAmount");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfReadingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "readingDate");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<MeterReading> _result = new ArrayList<MeterReading>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeterReading _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final double _tmpPreviousReading;
            _tmpPreviousReading = _cursor.getDouble(_cursorIndexOfPreviousReading);
            final double _tmpNewReading;
            _tmpNewReading = _cursor.getDouble(_cursorIndexOfNewReading);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpConsumedAmount;
            _tmpConsumedAmount = _cursor.getDouble(_cursorIndexOfConsumedAmount);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final long _tmpReadingDate;
            _tmpReadingDate = _cursor.getLong(_cursorIndexOfReadingDate);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new MeterReading(_tmpId,_tmpApartmentId,_tmpPreviousReading,_tmpNewReading,_tmpUnitPrice,_tmpConsumedAmount,_tmpTotalAmount,_tmpReadingDate,_tmpPeriod,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getMeterReadingById(final long id,
      final Continuation<? super MeterReading> $completion) {
    final String _sql = "SELECT * FROM meter_readings WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MeterReading>() {
      @Override
      @Nullable
      public MeterReading call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfPreviousReading = CursorUtil.getColumnIndexOrThrow(_cursor, "previousReading");
          final int _cursorIndexOfNewReading = CursorUtil.getColumnIndexOrThrow(_cursor, "newReading");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfConsumedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedAmount");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfReadingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "readingDate");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final MeterReading _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final double _tmpPreviousReading;
            _tmpPreviousReading = _cursor.getDouble(_cursorIndexOfPreviousReading);
            final double _tmpNewReading;
            _tmpNewReading = _cursor.getDouble(_cursorIndexOfNewReading);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpConsumedAmount;
            _tmpConsumedAmount = _cursor.getDouble(_cursorIndexOfConsumedAmount);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final long _tmpReadingDate;
            _tmpReadingDate = _cursor.getLong(_cursorIndexOfReadingDate);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new MeterReading(_tmpId,_tmpApartmentId,_tmpPreviousReading,_tmpNewReading,_tmpUnitPrice,_tmpConsumedAmount,_tmpTotalAmount,_tmpReadingDate,_tmpPeriod,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLastMeterReading(final long apartmentId,
      final Continuation<? super MeterReading> $completion) {
    final String _sql = "SELECT * FROM meter_readings WHERE apartmentId = ? ORDER BY readingDate DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, apartmentId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MeterReading>() {
      @Override
      @Nullable
      public MeterReading call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfPreviousReading = CursorUtil.getColumnIndexOrThrow(_cursor, "previousReading");
          final int _cursorIndexOfNewReading = CursorUtil.getColumnIndexOrThrow(_cursor, "newReading");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfConsumedAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "consumedAmount");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfReadingDate = CursorUtil.getColumnIndexOrThrow(_cursor, "readingDate");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final MeterReading _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final double _tmpPreviousReading;
            _tmpPreviousReading = _cursor.getDouble(_cursorIndexOfPreviousReading);
            final double _tmpNewReading;
            _tmpNewReading = _cursor.getDouble(_cursorIndexOfNewReading);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpConsumedAmount;
            _tmpConsumedAmount = _cursor.getDouble(_cursorIndexOfConsumedAmount);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final long _tmpReadingDate;
            _tmpReadingDate = _cursor.getLong(_cursorIndexOfReadingDate);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new MeterReading(_tmpId,_tmpApartmentId,_tmpPreviousReading,_tmpNewReading,_tmpUnitPrice,_tmpConsumedAmount,_tmpTotalAmount,_tmpReadingDate,_tmpPeriod,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
