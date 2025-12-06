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
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.balancetech.watermeterinvoice.data.entity.Apartment;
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
public final class ApartmentDao_Impl implements ApartmentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Apartment> __insertionAdapterOfApartment;

  private final EntityDeletionOrUpdateAdapter<Apartment> __deletionAdapterOfApartment;

  private final EntityDeletionOrUpdateAdapter<Apartment> __updateAdapterOfApartment;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllApartments;

  public ApartmentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfApartment = new EntityInsertionAdapter<Apartment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `apartments` (`id`,`apartmentNumber`,`floorNumber`,`blockNumber`,`ownerName`,`phone`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Apartment entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getApartmentNumber() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getApartmentNumber());
        }
        statement.bindLong(3, entity.getFloorNumber());
        if (entity.getBlockNumber() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getBlockNumber());
        }
        if (entity.getOwnerName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getOwnerName());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhone());
        }
      }
    };
    this.__deletionAdapterOfApartment = new EntityDeletionOrUpdateAdapter<Apartment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `apartments` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Apartment entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfApartment = new EntityDeletionOrUpdateAdapter<Apartment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `apartments` SET `id` = ?,`apartmentNumber` = ?,`floorNumber` = ?,`blockNumber` = ?,`ownerName` = ?,`phone` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Apartment entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getApartmentNumber() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getApartmentNumber());
        }
        statement.bindLong(3, entity.getFloorNumber());
        if (entity.getBlockNumber() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getBlockNumber());
        }
        if (entity.getOwnerName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getOwnerName());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhone());
        }
        statement.bindLong(7, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAllApartments = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM apartments";
        return _query;
      }
    };
  }

  @Override
  public Object insertApartment(final Apartment apartment,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfApartment.insertAndReturnId(apartment);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertApartments(final List<Apartment> apartments,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfApartment.insert(apartments);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteApartment(final Apartment apartment,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfApartment.handle(apartment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateApartment(final Apartment apartment,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfApartment.handle(apartment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllApartments(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllApartments.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAllApartments.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Apartment>> getAllApartments() {
    final String _sql = "SELECT * FROM apartments ORDER BY floorNumber, apartmentNumber";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"apartments"}, new Callable<List<Apartment>>() {
      @Override
      @NonNull
      public List<Apartment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentNumber");
          final int _cursorIndexOfFloorNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "floorNumber");
          final int _cursorIndexOfBlockNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "blockNumber");
          final int _cursorIndexOfOwnerName = CursorUtil.getColumnIndexOrThrow(_cursor, "ownerName");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final List<Apartment> _result = new ArrayList<Apartment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Apartment _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpApartmentNumber;
            if (_cursor.isNull(_cursorIndexOfApartmentNumber)) {
              _tmpApartmentNumber = null;
            } else {
              _tmpApartmentNumber = _cursor.getString(_cursorIndexOfApartmentNumber);
            }
            final int _tmpFloorNumber;
            _tmpFloorNumber = _cursor.getInt(_cursorIndexOfFloorNumber);
            final String _tmpBlockNumber;
            if (_cursor.isNull(_cursorIndexOfBlockNumber)) {
              _tmpBlockNumber = null;
            } else {
              _tmpBlockNumber = _cursor.getString(_cursorIndexOfBlockNumber);
            }
            final String _tmpOwnerName;
            if (_cursor.isNull(_cursorIndexOfOwnerName)) {
              _tmpOwnerName = null;
            } else {
              _tmpOwnerName = _cursor.getString(_cursorIndexOfOwnerName);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            _item = new Apartment(_tmpId,_tmpApartmentNumber,_tmpFloorNumber,_tmpBlockNumber,_tmpOwnerName,_tmpPhone);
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
  public Object getApartmentById(final long id, final Continuation<? super Apartment> $completion) {
    final String _sql = "SELECT * FROM apartments WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Apartment>() {
      @Override
      @Nullable
      public Apartment call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentNumber");
          final int _cursorIndexOfFloorNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "floorNumber");
          final int _cursorIndexOfBlockNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "blockNumber");
          final int _cursorIndexOfOwnerName = CursorUtil.getColumnIndexOrThrow(_cursor, "ownerName");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final Apartment _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpApartmentNumber;
            if (_cursor.isNull(_cursorIndexOfApartmentNumber)) {
              _tmpApartmentNumber = null;
            } else {
              _tmpApartmentNumber = _cursor.getString(_cursorIndexOfApartmentNumber);
            }
            final int _tmpFloorNumber;
            _tmpFloorNumber = _cursor.getInt(_cursorIndexOfFloorNumber);
            final String _tmpBlockNumber;
            if (_cursor.isNull(_cursorIndexOfBlockNumber)) {
              _tmpBlockNumber = null;
            } else {
              _tmpBlockNumber = _cursor.getString(_cursorIndexOfBlockNumber);
            }
            final String _tmpOwnerName;
            if (_cursor.isNull(_cursorIndexOfOwnerName)) {
              _tmpOwnerName = null;
            } else {
              _tmpOwnerName = _cursor.getString(_cursorIndexOfOwnerName);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            _result = new Apartment(_tmpId,_tmpApartmentNumber,_tmpFloorNumber,_tmpBlockNumber,_tmpOwnerName,_tmpPhone);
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
