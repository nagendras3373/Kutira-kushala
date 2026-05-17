package com.mindmatrix.kutirakushala.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/mindmatrix/kutirakushala/data/LocalOrderManager;", "", "()V", "KEY_ORDERS", "", "PREFS_NAME", "clearOrders", "", "context", "Landroid/content/Context;", "getOrders", "", "Lcom/mindmatrix/kutirakushala/ui/orders/OrderModel;", "saveOrder", "order", "app_debug"})
public final class LocalOrderManager {
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String PREFS_NAME = "kutirakushala_orders";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_ORDERS = "saved_orders_json";
    @org.jetbrains.annotations.NotNull
    public static final com.mindmatrix.kutirakushala.data.LocalOrderManager INSTANCE = null;
    
    private LocalOrderManager() {
        super();
    }
    
    public final void saveOrder(@org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    com.mindmatrix.kutirakushala.ui.orders.OrderModel order) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.mindmatrix.kutirakushala.ui.orders.OrderModel> getOrders(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
        return null;
    }
    
    public final void clearOrders(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
    }
}