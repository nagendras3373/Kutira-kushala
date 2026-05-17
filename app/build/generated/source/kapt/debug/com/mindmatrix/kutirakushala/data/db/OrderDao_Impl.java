package com.mindmatrix.kutirakushala.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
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

@SuppressWarnings({"unchecked", "deprecation"})
public final class OrderDao_Impl implements OrderDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<OrderEntity> __insertionAdapterOfOrderEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public OrderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfOrderEntity = new EntityInsertionAdapter<OrderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `orders` (`id`,`orderId`,`productName`,`productEmoji`,`productDesc`,`qty`,`unitPrice`,`total`,`status`,`statusEmoji`,`buyerName`,`buyerLocation`,`buyerPhone`,`orderDate`,`category`,`capacityStatus`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final OrderEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getOrderId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getOrderId());
        }
        if (entity.getProductName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getProductName());
        }
        if (entity.getProductEmoji() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getProductEmoji());
        }
        if (entity.getProductDesc() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getProductDesc());
        }
        statement.bindLong(6, entity.getQty());
        statement.bindDouble(7, entity.getUnitPrice());
        statement.bindDouble(8, entity.getTotal());
        if (entity.getStatus() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStatus());
        }
        if (entity.getStatusEmoji() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getStatusEmoji());
        }
        if (entity.getBuyerName() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getBuyerName());
        }
        if (entity.getBuyerLocation() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getBuyerLocation());
        }
        if (entity.getBuyerPhone() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getBuyerPhone());
        }
        if (entity.getOrderDate() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getOrderDate());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getCategory());
        }
        if (entity.getCapacityStatus() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getCapacityStatus());
        }
        statement.bindLong(17, entity.getCreatedAt());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM orders";
        return _query;
      }
    };
  }

  @Override
  public Object insertOrder(final OrderEntity order, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfOrderEntity.insertAndReturnId(order);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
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
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<OrderEntity>> getAllOrdersLive() {
    final String _sql = "SELECT * FROM orders ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"orders"}, false, new Callable<List<OrderEntity>>() {
      @Override
      @Nullable
      public List<OrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfOrderId = CursorUtil.getColumnIndexOrThrow(_cursor, "orderId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfProductEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "productEmoji");
          final int _cursorIndexOfProductDesc = CursorUtil.getColumnIndexOrThrow(_cursor, "productDesc");
          final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfTotal = CursorUtil.getColumnIndexOrThrow(_cursor, "total");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfStatusEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "statusEmoji");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerLocation");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCapacityStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "capacityStatus");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<OrderEntity> _result = new ArrayList<OrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final OrderEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpOrderId;
            if (_cursor.isNull(_cursorIndexOfOrderId)) {
              _tmpOrderId = null;
            } else {
              _tmpOrderId = _cursor.getString(_cursorIndexOfOrderId);
            }
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            final String _tmpProductEmoji;
            if (_cursor.isNull(_cursorIndexOfProductEmoji)) {
              _tmpProductEmoji = null;
            } else {
              _tmpProductEmoji = _cursor.getString(_cursorIndexOfProductEmoji);
            }
            final String _tmpProductDesc;
            if (_cursor.isNull(_cursorIndexOfProductDesc)) {
              _tmpProductDesc = null;
            } else {
              _tmpProductDesc = _cursor.getString(_cursorIndexOfProductDesc);
            }
            final int _tmpQty;
            _tmpQty = _cursor.getInt(_cursorIndexOfQty);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpStatusEmoji;
            if (_cursor.isNull(_cursorIndexOfStatusEmoji)) {
              _tmpStatusEmoji = null;
            } else {
              _tmpStatusEmoji = _cursor.getString(_cursorIndexOfStatusEmoji);
            }
            final String _tmpBuyerName;
            if (_cursor.isNull(_cursorIndexOfBuyerName)) {
              _tmpBuyerName = null;
            } else {
              _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            }
            final String _tmpBuyerLocation;
            if (_cursor.isNull(_cursorIndexOfBuyerLocation)) {
              _tmpBuyerLocation = null;
            } else {
              _tmpBuyerLocation = _cursor.getString(_cursorIndexOfBuyerLocation);
            }
            final String _tmpBuyerPhone;
            if (_cursor.isNull(_cursorIndexOfBuyerPhone)) {
              _tmpBuyerPhone = null;
            } else {
              _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            }
            final String _tmpOrderDate;
            if (_cursor.isNull(_cursorIndexOfOrderDate)) {
              _tmpOrderDate = null;
            } else {
              _tmpOrderDate = _cursor.getString(_cursorIndexOfOrderDate);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpCapacityStatus;
            if (_cursor.isNull(_cursorIndexOfCapacityStatus)) {
              _tmpCapacityStatus = null;
            } else {
              _tmpCapacityStatus = _cursor.getString(_cursorIndexOfCapacityStatus);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new OrderEntity(_tmpId,_tmpOrderId,_tmpProductName,_tmpProductEmoji,_tmpProductDesc,_tmpQty,_tmpUnitPrice,_tmpTotal,_tmpStatus,_tmpStatusEmoji,_tmpBuyerName,_tmpBuyerLocation,_tmpBuyerPhone,_tmpOrderDate,_tmpCategory,_tmpCapacityStatus,_tmpCreatedAt);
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
  public Object getAllOrders(final Continuation<? super List<OrderEntity>> $completion) {
    final String _sql = "SELECT * FROM orders ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<OrderEntity>>() {
      @Override
      @NonNull
      public List<OrderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfOrderId = CursorUtil.getColumnIndexOrThrow(_cursor, "orderId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfProductEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "productEmoji");
          final int _cursorIndexOfProductDesc = CursorUtil.getColumnIndexOrThrow(_cursor, "productDesc");
          final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfTotal = CursorUtil.getColumnIndexOrThrow(_cursor, "total");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfStatusEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "statusEmoji");
          final int _cursorIndexOfBuyerName = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerName");
          final int _cursorIndexOfBuyerLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerLocation");
          final int _cursorIndexOfBuyerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "buyerPhone");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCapacityStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "capacityStatus");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<OrderEntity> _result = new ArrayList<OrderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final OrderEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpOrderId;
            if (_cursor.isNull(_cursorIndexOfOrderId)) {
              _tmpOrderId = null;
            } else {
              _tmpOrderId = _cursor.getString(_cursorIndexOfOrderId);
            }
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            final String _tmpProductEmoji;
            if (_cursor.isNull(_cursorIndexOfProductEmoji)) {
              _tmpProductEmoji = null;
            } else {
              _tmpProductEmoji = _cursor.getString(_cursorIndexOfProductEmoji);
            }
            final String _tmpProductDesc;
            if (_cursor.isNull(_cursorIndexOfProductDesc)) {
              _tmpProductDesc = null;
            } else {
              _tmpProductDesc = _cursor.getString(_cursorIndexOfProductDesc);
            }
            final int _tmpQty;
            _tmpQty = _cursor.getInt(_cursorIndexOfQty);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpStatusEmoji;
            if (_cursor.isNull(_cursorIndexOfStatusEmoji)) {
              _tmpStatusEmoji = null;
            } else {
              _tmpStatusEmoji = _cursor.getString(_cursorIndexOfStatusEmoji);
            }
            final String _tmpBuyerName;
            if (_cursor.isNull(_cursorIndexOfBuyerName)) {
              _tmpBuyerName = null;
            } else {
              _tmpBuyerName = _cursor.getString(_cursorIndexOfBuyerName);
            }
            final String _tmpBuyerLocation;
            if (_cursor.isNull(_cursorIndexOfBuyerLocation)) {
              _tmpBuyerLocation = null;
            } else {
              _tmpBuyerLocation = _cursor.getString(_cursorIndexOfBuyerLocation);
            }
            final String _tmpBuyerPhone;
            if (_cursor.isNull(_cursorIndexOfBuyerPhone)) {
              _tmpBuyerPhone = null;
            } else {
              _tmpBuyerPhone = _cursor.getString(_cursorIndexOfBuyerPhone);
            }
            final String _tmpOrderDate;
            if (_cursor.isNull(_cursorIndexOfOrderDate)) {
              _tmpOrderDate = null;
            } else {
              _tmpOrderDate = _cursor.getString(_cursorIndexOfOrderDate);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpCapacityStatus;
            if (_cursor.isNull(_cursorIndexOfCapacityStatus)) {
              _tmpCapacityStatus = null;
            } else {
              _tmpCapacityStatus = _cursor.getString(_cursorIndexOfCapacityStatus);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new OrderEntity(_tmpId,_tmpOrderId,_tmpProductName,_tmpProductEmoji,_tmpProductDesc,_tmpQty,_tmpUnitPrice,_tmpTotal,_tmpStatus,_tmpStatusEmoji,_tmpBuyerName,_tmpBuyerLocation,_tmpBuyerPhone,_tmpOrderDate,_tmpCategory,_tmpCapacityStatus,_tmpCreatedAt);
            _result.add(_item);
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
