package com.mindmatrix.kutirakushala;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/mindmatrix/kutirakushala/ProductDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "availableQty", "", "binding", "Lcom/mindmatrix/kutirakushala/databinding/ActivityProductDetailBinding;", "capacityStatus", "", "category", "productDesc", "productName", "unitPrice", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "saveOrderToRoom", "qty", "showQuantityDialog", "app_debug"})
public final class ProductDetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.mindmatrix.kutirakushala.databinding.ActivityProductDetailBinding binding;
    @org.jetbrains.annotations.NotNull
    private java.lang.String productName = "";
    @org.jetbrains.annotations.NotNull
    private java.lang.String productDesc = "";
    private double unitPrice = 0.0;
    private int availableQty = 0;
    @org.jetbrains.annotations.NotNull
    private java.lang.String category = "";
    @org.jetbrains.annotations.NotNull
    private java.lang.String capacityStatus = "Ready to take orders";
    
    public ProductDetailActivity() {
        super();
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void showQuantityDialog() {
    }
    
    private final void saveOrderToRoom(int qty) {
    }
}