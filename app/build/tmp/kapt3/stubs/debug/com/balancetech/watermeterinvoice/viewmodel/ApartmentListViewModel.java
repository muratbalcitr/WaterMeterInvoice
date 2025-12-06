package com.balancetech.watermeterinvoice.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/balancetech/watermeterinvoice/viewmodel/ApartmentListViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;", "(Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;)V", "_selectedPeriod", "Landroidx/lifecycle/MutableLiveData;", "", "allPeriods", "Landroidx/lifecycle/LiveData;", "", "getAllPeriods", "()Landroidx/lifecycle/LiveData;", "apartmentInvoiceInfo", "Lcom/balancetech/watermeterinvoice/data/entity/ApartmentInvoiceInfo;", "getApartmentInvoiceInfo", "selectedPeriod", "getSelectedPeriod", "getCurrentPeriod", "setPeriod", "", "period", "app_debug"})
public final class ApartmentListViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _selectedPeriod = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> selectedPeriod = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> allPeriods = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo>> apartmentInvoiceInfo = null;
    
    public ApartmentListViewModel(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getSelectedPeriod() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.String>> getAllPeriods() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo>> getApartmentInvoiceInfo() {
        return null;
    }
    
    public final void setPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrentPeriod() {
        return null;
    }
}