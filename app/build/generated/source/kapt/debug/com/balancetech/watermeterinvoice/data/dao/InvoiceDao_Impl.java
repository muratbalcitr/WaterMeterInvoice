package com.balancetech.watermeterinvoice.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.balancetech.watermeterinvoice.data.entity.Invoice;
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
public final class InvoiceDao_Impl implements InvoiceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Invoice> __insertionAdapterOfInvoice;

  private final EntityDeletionOrUpdateAdapter<Invoice> __deletionAdapterOfInvoice;

  private final EntityDeletionOrUpdateAdapter<Invoice> __updateAdapterOfInvoice;

  private final SharedSQLiteStatement __preparedStmtOfDeleteInvoicesByPeriod;

  public InvoiceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfInvoice = new EntityInsertionAdapter<Invoice>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `invoices` (`id`,`apartmentId`,`meterReadingId`,`period`,`amount`,`paymentStatus`,`paymentDate`,`creationDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Invoice entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getApartmentId());
        statement.bindLong(3, entity.getMeterReadingId());
        if (entity.getPeriod() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPeriod());
        }
        statement.bindDouble(5, entity.getAmount());
        final int _tmp = entity.getPaymentStatus() ? 1 : 0;
        statement.bindLong(6, _tmp);
        if (entity.getPaymentDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getPaymentDate());
        }
        statement.bindLong(8, entity.getCreationDate());
      }
    };
    this.__deletionAdapterOfInvoice = new EntityDeletionOrUpdateAdapter<Invoice>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `invoices` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Invoice entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfInvoice = new EntityDeletionOrUpdateAdapter<Invoice>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `invoices` SET `id` = ?,`apartmentId` = ?,`meterReadingId` = ?,`period` = ?,`amount` = ?,`paymentStatus` = ?,`paymentDate` = ?,`creationDate` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Invoice entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getApartmentId());
        statement.bindLong(3, entity.getMeterReadingId());
        if (entity.getPeriod() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPeriod());
        }
        statement.bindDouble(5, entity.getAmount());
        final int _tmp = entity.getPaymentStatus() ? 1 : 0;
        statement.bindLong(6, _tmp);
        if (entity.getPaymentDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getPaymentDate());
        }
        statement.bindLong(8, entity.getCreationDate());
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteInvoicesByPeriod = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM invoices WHERE period = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertInvoice(final Invoice invoice, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfInvoice.insertAndReturnId(invoice);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertInvoices(final List<Invoice> invoices,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfInvoice.insert(invoices);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteInvoice(final Invoice invoice, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfInvoice.handle(invoice);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateInvoice(final Invoice invoice, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfInvoice.handle(invoice);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteInvoicesByPeriod(final String period,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteInvoicesByPeriod.acquire();
        int _argIndex = 1;
        if (period == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, period);
        }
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
          __preparedStmtOfDeleteInvoicesByPeriod.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Invoice>> getInvoicesByPeriod(final String period) {
    final String _sql = "SELECT * FROM invoices WHERE period = ? ORDER BY creationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (period == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, period);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"invoices"}, new Callable<List<Invoice>>() {
      @Override
      @NonNull
      public List<Invoice> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfMeterReadingId = CursorUtil.getColumnIndexOrThrow(_cursor, "meterReadingId");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfPaymentDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentDate");
          final int _cursorIndexOfCreationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "creationDate");
          final List<Invoice> _result = new ArrayList<Invoice>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Invoice _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final long _tmpMeterReadingId;
            _tmpMeterReadingId = _cursor.getLong(_cursorIndexOfMeterReadingId);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final boolean _tmpPaymentStatus;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfPaymentStatus);
            _tmpPaymentStatus = _tmp != 0;
            final Long _tmpPaymentDate;
            if (_cursor.isNull(_cursorIndexOfPaymentDate)) {
              _tmpPaymentDate = null;
            } else {
              _tmpPaymentDate = _cursor.getLong(_cursorIndexOfPaymentDate);
            }
            final long _tmpCreationDate;
            _tmpCreationDate = _cursor.getLong(_cursorIndexOfCreationDate);
            _item = new Invoice(_tmpId,_tmpApartmentId,_tmpMeterReadingId,_tmpPeriod,_tmpAmount,_tmpPaymentStatus,_tmpPaymentDate,_tmpCreationDate);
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
  public Flow<List<Invoice>> getInvoicesByApartmentId(final long apartmentId) {
    final String _sql = "SELECT * FROM invoices WHERE apartmentId = ? ORDER BY creationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, apartmentId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"invoices"}, new Callable<List<Invoice>>() {
      @Override
      @NonNull
      public List<Invoice> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfMeterReadingId = CursorUtil.getColumnIndexOrThrow(_cursor, "meterReadingId");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfPaymentDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentDate");
          final int _cursorIndexOfCreationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "creationDate");
          final List<Invoice> _result = new ArrayList<Invoice>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Invoice _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final long _tmpMeterReadingId;
            _tmpMeterReadingId = _cursor.getLong(_cursorIndexOfMeterReadingId);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final boolean _tmpPaymentStatus;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfPaymentStatus);
            _tmpPaymentStatus = _tmp != 0;
            final Long _tmpPaymentDate;
            if (_cursor.isNull(_cursorIndexOfPaymentDate)) {
              _tmpPaymentDate = null;
            } else {
              _tmpPaymentDate = _cursor.getLong(_cursorIndexOfPaymentDate);
            }
            final long _tmpCreationDate;
            _tmpCreationDate = _cursor.getLong(_cursorIndexOfCreationDate);
            _item = new Invoice(_tmpId,_tmpApartmentId,_tmpMeterReadingId,_tmpPeriod,_tmpAmount,_tmpPaymentStatus,_tmpPaymentDate,_tmpCreationDate);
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
  public Flow<List<Invoice>> getAllInvoices() {
    final String _sql = "SELECT * FROM invoices ORDER BY creationDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"invoices"}, new Callable<List<Invoice>>() {
      @Override
      @NonNull
      public List<Invoice> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApartmentId = CursorUtil.getColumnIndexOrThrow(_cursor, "apartmentId");
          final int _cursorIndexOfMeterReadingId = CursorUtil.getColumnIndexOrThrow(_cursor, "meterReadingId");
          final int _cursorIndexOfPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "period");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaymentStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentStatus");
          final int _cursorIndexOfPaymentDate = CursorUtil.getColumnIndexOrThrow(_cursor, "paymentDate");
          final int _cursorIndexOfCreationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "creationDate");
          final List<Invoice> _result = new ArrayList<Invoice>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Invoice _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpApartmentId;
            _tmpApartmentId = _cursor.getLong(_cursorIndexOfApartmentId);
            final long _tmpMeterReadingId;
            _tmpMeterReadingId = _cursor.getLong(_cursorIndexOfMeterReadingId);
            final String _tmpPeriod;
            if (_cursor.isNull(_cursorIndexOfPeriod)) {
              _tmpPeriod = null;
            } else {
              _tmpPeriod = _cursor.getString(_cursorIndexOfPeriod);
            }
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final boolean _tmpPaymentStatus;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfPaymentStatus);
            _tmpPaymentStatus = _tmp != 0;
            final Long _tmpPaymentDate;
            if (_cursor.isNull(_cursorIndexOfPaymentDate)) {
              _tmpPaymentDate = null;
            } else {
              _tmpPaymentDate = _cursor.getLong(_cursorIndexOfPaymentDate);
            }
            final long _tmpCreationDate;
            _tmpCreationDate = _cursor.getLong(_cursorIndexOfCreationDate);
            _item = new Invoice(_tmpId,_tmpApartmentId,_tmpMeterReadingId,_tmpPeriod,_tmpAmount,_tmpPaymentStatus,_tmpPaymentDate,_tmpCreationDate);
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
  public Flow<List<String>> getAllPeriods() {
    final String _sql = "SELECT DISTINCT period FROM invoices ORDER BY period DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"invoices"}, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getString(0);
            }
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
