package com.balancetech.watermeterinvoice.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\nH\'J\u0018\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/balancetech/watermeterinvoice/data/dao/ApartmentDao;", "", "deleteAllApartments", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteApartment", "apartment", "Lcom/balancetech/watermeterinvoice/data/entity/Apartment;", "(Lcom/balancetech/watermeterinvoice/data/entity/Apartment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllApartments", "Lkotlinx/coroutines/flow/Flow;", "", "getApartmentById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertApartment", "insertApartments", "apartments", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateApartment", "app_debug"})
@androidx.room.Dao()
public abstract interface ApartmentDao {
    
    @androidx.room.Query(value = "SELECT * FROM apartments ORDER BY floorNumber, apartmentNumber")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment>> getAllApartments();
    
    @androidx.room.Query(value = "SELECT * FROM apartments WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getApartmentById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.balancetech.watermeterinvoice.data.entity.Apartment> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertApartments(@org.jetbrains.annotations.NotNull()
    java.util.List<com.balancetech.watermeterinvoice.data.entity.Apartment> apartments, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteApartment(@org.jetbrains.annotations.NotNull()
    com.balancetech.watermeterinvoice.data.entity.Apartment apartment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM apartments")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAllApartments(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}