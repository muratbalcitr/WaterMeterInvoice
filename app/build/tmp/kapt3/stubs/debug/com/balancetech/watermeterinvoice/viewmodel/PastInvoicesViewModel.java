package com.balancetech.watermeterinvoice.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/balancetech/watermeterinvoice/viewmodel/PastInvoicesViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;", "(Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;)V", "allInvoices", "Landroidx/lifecycle/LiveData;", "", "Lcom/balancetech/watermeterinvoice/data/entity/Invoice;", "getAllInvoices", "()Landroidx/lifecycle/LiveData;", "allPeriods", "", "getAllPeriods", "app_debug"})
public final class PastInvoicesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> allInvoices = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> allPeriods = null;
    
    public PastInvoicesViewModel(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getAllInvoices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> getAllPeriods() {
        return null;
    }
}