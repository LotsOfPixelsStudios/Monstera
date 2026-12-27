package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class TradeTable : MonsteraRawFile() {
    @SerializedName("display_name")
    @Expose
    var displayName: String? = null
        
    @SerializedName("table")
    @Expose
    var table: String? = null
        
    @SerializedName("convert_trades_economy")
    @Expose
    var convertTradesEconomy: Boolean? = null

    /**
     * Used to determine if trading with entity opens the new trade screen.
     */
    @SerializedName("new_screen")
    @Expose
    var newScreen: Boolean? = null

    /**
     * Determines if the trades should persist when the mob transforms. This makes it so that the next time
     * the mob is transformed to something with a trade_table or economy_trade_table, then it keeps their
     * trades.
     */
    @SerializedName("persist_trades")
    @Expose
    var persistTrades: Boolean? = null
}
