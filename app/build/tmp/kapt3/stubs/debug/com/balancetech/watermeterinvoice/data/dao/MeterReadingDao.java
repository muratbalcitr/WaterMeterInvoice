package com.balancetech.watermeterinvoice.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000b\u001a\u00020\fH\'J\u001c\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0016"}, d2 = {"Lcom/balancetech/watermeterinvoice/data/dao/MeterReadingDao;", "", "deleteMeterReading", "", "meterReading", "Lcom/balancetech/watermeterinvoice/data/entity/MeterReading;", "(Lcom/balancetech/watermeterinvoice/data/entity/MeterReading;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMeterReadings", "Lkotlinx/coroutines/flow/Flow;", "", "getLastMeterReading", "apartmentId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMeterReadingById", "id", "getMeterReadingsByApartmentId", "getMeterReadingsByPeriod", "period", "", "insertMeterReading", "updateMeterReading", "app_debug"})
@androidx.room.Dao()
public abstract interface MeterReadingDao {
    
    @androidx.room.Query(value = "SELECT * FROM meter_readings ORDER BY readingDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getAllMeterReadings();
    
    @androidx.room.Query(value = "SELECT * FROM meter_readings WHERE apartmentId = :apartmentId ORDER BY readingDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getMeterReadingsByApartmentId(long apartmentId);
    
    @androidx.room.Query(value = "SELECT * FROM meter_readings WHERE period = :period")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.MeterReading>> getMeterReadingsByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period);
    
    @androidx.room.Query(value = "SELECT * FROM meter_readings WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMeterReadingById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.MeterReading> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM meter_readings WHERE apartmentId = :apartmentId ORDER BY readingDate DESC LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLastMeterReading(long apartmentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.MeterReading> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMeterReading(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.MeterReading meterReading, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateMeterReading(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.MeterReading meterReading, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMeterReading(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.MeterReading meterReading, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}