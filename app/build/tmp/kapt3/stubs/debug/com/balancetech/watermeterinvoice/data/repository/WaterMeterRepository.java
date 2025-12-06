package com.balancetech.watermeterinvoice.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000fJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00100\u000fJ\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u000fJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00100\u000fJ\u0018\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u0016J\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00100\u000f2\u0006\u0010\u001f\u001a\u00020\u0019J\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u0016J\u0018\u0010!\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001f\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u000f2\u0006\u0010\u001f\u001a\u00020\u0019J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u0016J\u0016\u0010$\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010%\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0086@\u00a2\u0006\u0002\u0010\'J\u0016\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010-JB\u0010.\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\u00162\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0016H\u0086@\u00a2\u0006\u0002\u00104J\u0016\u00105\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u00106\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2 = {"Lcom/balancetech/watermeterinvoice/data/repository/WaterMeterRepository;", "", "apartmentDao", "Lcom/balancetech/watermeterinvoice/data/dao/ApartmentDao;", "meterReadingDao", "Lcom/balancetech/watermeterinvoice/data/dao/MeterReadingDao;", "invoiceDao", "Lcom/balancetech/watermeterinvoice/data/dao/InvoiceDao;", "(Lcom/balancetech/watermeterinvoice/data/dao/ApartmentDao;Lcom/balancetech/watermeterinvoice/data/dao/MeterReadingDao;Lcom/balancetech/watermeterinvoice/data/dao/InvoiceDao;)V", "deleteApartment", "", "apartment", "Lcom/balancetech/watermeterinvoice/data/entity/Apartment;", "(Lcom/balancetech/watermeterinvoice/data/entity/Apartment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllApartments", "Lkotlinx/coroutines/flow/Flow;", "", "getAllInvoices", "Lcom/balancetech/watermeterinvoice/data/entity/Invoice;", "getAllMeterReadings", "Lcom/balancetech/watermeterinvoice/data/entity/MeterReading;", "getAllPeriods", "", "getApartmentById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getApartmentInvoiceInfoByPeriod", "Lcom/balancetech/watermeterinvoice/data/entity/ApartmentInvoiceInfo;", "period", "getInvoicesByApartmentId", "apartmentId", "getInvoicesByPeriod", "getLastMeterReading", "getMeterReadingsByApartmentId", "getMeterReadingsByPeriod", "insertApartment", "insertApartments", "apartments", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertInvoice", "invoice", "(Lcom/balancetech/watermeterinvoice/data/entity/Invoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMeterReading", "meterReading", "(Lcom/balancetech/watermeterinvoice/data/entity/MeterReading;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveMeterReadingAndInvoice", "previousReading", "", "newReading", "unitPrice", "notes", "(JDDDLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateApartment", "updateInvoice", "app_debug"})
public final class WaterMeterRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.dao.ApartmentDao apartmentDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.dao.MeterReadingDao meterReadingDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.balancetech.watermeterinvoice.data.dao.InvoiceDao invoiceDao = null;
    
    public WaterMeterRepository(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.dao.ApartmentDao apartmentDao, @org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.dao.MeterReadingDao meterReadingDao, @org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.dao.InvoiceDao invoiceDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment>> getAllApartments() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getApartmentById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.Apartment> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertApartments(@org.jetbrains.annotations.NotNull()
    java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment> apartments, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getAllMeterReadings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getMeterReadingsByApartmentId(long apartmentId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getMeterReadingsByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLastMeterReading(long apartmentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.MeterReading> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertMeterReading(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.MeterReading meterReading, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getAllInvoices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getInvoicesByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getInvoicesByApartmentId(long apartmentId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> getAllPeriods() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertInvoice(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Invoice invoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateInvoice(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Invoice invoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo>> getApartmentInvoiceInfoByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveMeterReadingAndInvoice(long apartmentId, double previousReading, double newReading, double unitPrice, @org.jetbrains.annotations.NotNull()
    java.lang.String period, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
}