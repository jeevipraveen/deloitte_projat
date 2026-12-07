package com.example.deloitteprojat.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AppDao {

    // Accounts
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccounts(accounts: List<AccountEntity>)

    @Query("SELECT * FROM accounts")
    suspend fun getAccounts(): List<AccountEntity>

    // Contacts
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContacts(contacts: List<ContactEntity>)

    @Query("SELECT * FROM contacts")
    suspend fun getContacts(): List<ContactEntity>

    // Products
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<ProductEntity>)

    @Query("SELECT * FROM products")
    suspend fun getProducts(): List<ProductEntity>

    // Channel Types
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChannelTypes(items: List<ChannelTypeEntity>)

    @Query("SELECT * FROM channel_types")
    suspend fun getChannelTypes(): List<ChannelTypeEntity>
}