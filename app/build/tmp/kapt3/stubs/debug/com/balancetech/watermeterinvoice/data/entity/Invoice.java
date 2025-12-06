package com.balancetech.watermeterinvoice.data.entity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J`\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010&J\u0013\u0010\'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\t\u0010+\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006,"}, d2 = {"Lcom/balancetech/watermeterinvoice/data/entity/Invoice;", "", "id", "", "apartmentId", "meterReadingId", "period", "", "amount", "", "paymentStatus", "", "paymentDate", "creationDate", "(JJJLjava/lang/String;DZLjava/lang/Long;J)V", "getAmount", "()D", "getApartmentId", "()J", "getCreationDate", "getId", "getMeterReadingId", "getPaymentDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPaymentStatus", "()Z", "getPeriod", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JJJLjava/lang/String;DZLjava/lang/Long;J)Lcom/balancetech/watermeterinvoice/data/entity/Invoice;", "equals", "other", "hashCode", "", "toString", "app_debug"})
@androidx.room.Entity(tableName = "invoices", foreignKeys = {@androidx.room.ForeignKey(entity = com.balancetech.watermeterinvoice.data.entity.Apartment.class, parentColumns = {"id"}, childColumns = {"apartmentId"}, onDelete = 5), @androidx.room.ForeignKey(entity = com.balancetech.watermeterinvoice.data.entity.MeterReading.class, parentColumns = {"id"}, childColumns = {"meterReadingId"}, onDelete = 5)}, indices = {@androidx.room.Index(value = {"apartmentId"}), @androidx.room.Index(value = {"meterReadingId"})})
public final class Invoice {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    private final long apartmentId = 0L;
    private final long meterReadingId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String period = null;
    private final double amount = 0.0;
    private final boolean paymentStatus = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long paymentDate = null;
    private final long creationDate = 0L;
    
    public Invoice(long id, long apartmentId, long meterReadingId, @org.jetbrains.annotations.NotNull()
    java.lang.String period, double amount, boolean paymentStatus, @org.jetbrains.annotations.Nullable()
    java.lang.Long paymentDate, long creationDate) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    public final long getApartmentId() {
        return 0L;
    }
    
    public final long getMeterReadingId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPeriod() {
        return null;
    }
    
    public final double getAmount() {
        return 0.0;
    }
    
    public final boolean getPaymentStatus() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getPaymentDate() {
        return null;
    }
    
    public final long getCreationDate() {
        return 0L;
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final long component2() {
        return 0L;
    }
    
    public final long component3() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component7() {
        return null;
    }
    
    public final long component8() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.balancetech.watermeterinvoice.data.entity.Invoice copy(long id, long apartmentId, long meterReadingId, @org.jetbrains.annotations.NotNull()
    java.lang.String period, double amount, boolean paymentStatus, @org.jetbrains.annotations.Nullable()
    java.lang.Long paymentDate, long creationDate) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}