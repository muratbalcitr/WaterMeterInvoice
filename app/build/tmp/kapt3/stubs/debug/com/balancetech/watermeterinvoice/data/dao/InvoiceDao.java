package com.balancetech.watermeterinvoice.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\fH\'J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\fH\'J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f2\u0006\u0010\u0010\u001a\u00020\u0011H\'J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f2\u0006\u0010\b\u001a\u00020\tH\'J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u00a7@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0018"}, d2 = {"Lcom/balancetech/watermeterinvoice/data/dao/InvoiceDao;", "", "deleteInvoice", "", "invoice", "Lcom/balancetech/watermeterinvoice/data/entity/Invoice;", "(Lcom/balancetech/watermeterinvoice/data/entity/Invoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteInvoicesByPeriod", "period", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllInvoices", "Lkotlinx/coroutines/flow/Flow;", "", "getAllPeriods", "getInvoicesByApartmentId", "apartmentId", "", "getInvoicesByPeriod", "insertInvoice", "insertInvoices", "invoices", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateInvoice", "app_debug"})
@androidx.room.Dao()
public abstract interface InvoiceDao {
    
    @androidx.room.Query(value = "SELECT * FROM invoices WHERE period = :period ORDER BY creationDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getInvoicesByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period);
    
    @androidx.room.Query(value = "SELECT * FROM invoices WHERE apartmentId = :apartmentId ORDER BY creationDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getInvoicesByApartmentId(long apartmentId);
    
    @androidx.room.Query(value = "SELECT * FROM invoices ORDER BY creationDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice>> getAllInvoices();
    
    @androidx.room.Query(value = "SELECT DISTINCT period FROM invoices ORDER BY period DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> getAllPeriods();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertInvoice(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Invoice invoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertInvoices(@org.jetbrains.annotations.NotNull()
    java.util.List<com.balancetech.watermeterinvoice.data.entity.Invoice> invoices, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateInvoice(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Invoice invoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteInvoice(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Invoice invoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM invoices WHERE period = :period")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteInvoicesByPeriod(@org.jetbrains.annotations.NotNull()
    java.lang.String period, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}