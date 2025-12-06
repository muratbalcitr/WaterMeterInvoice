package com.balancetech.watermeterinvoice.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J:\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u001fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/balancetech/watermeterinvoice/viewmodel/CalculationViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;", "(Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;)V", "_calculationResult", "Landroidx/lifecycle/MutableLiveData;", "", "_isLoading", "", "apartments", "Landroidx/lifecycle/LiveData;", "", "Lcom/balancetech/watermeterinvoice/data/entity/Apartment;", "getApartments", "()Landroidx/lifecycle/LiveData;", "calculationResult", "getCalculationResult", "isLoading", "calculateAndSave", "", "apartmentId", "", "previousReading", "", "newReading", "unitPrice", "period", "notes", "getLastMeterReading", "Lcom/balancetech/watermeterinvoice/data/entity/MeterReading;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class CalculationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment>> apartments = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _calculationResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> calculationResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _isLoading = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading = null;
    
    public CalculationViewModel(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment>> getApartments() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getCalculationResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading() {
        return null;
    }
    
    public final void calculateAndSave(long apartmentId, double previousReading, double newReading, double unitPrice, @org.jetbrains.annotations.NotNull()
    java.lang.String period, @org.jetbrains.annotations.Nullable()
    java.lang.String notes) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLastMeterReading(long apartmentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.MeterReading> $completion) {
        return null;
    }
}