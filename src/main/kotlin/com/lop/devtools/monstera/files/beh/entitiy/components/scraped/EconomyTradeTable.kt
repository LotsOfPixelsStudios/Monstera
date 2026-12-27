package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.tables.trading.BehEconomyTrades
import com.lop.devtools.monstera.getMonsteraLogger

class EconomyTradeTable : MonsteraRawFile() {
    @SerializedName("display_name")
    @Expose
    var displayName: String? = null


    @SerializedName("table")
    @Expose
    var table: String? = null

    /**
     * ```
     * table("name") {
     *     tier {  }
     * }
     * ```
     */
    fun table(tableName: String, data: BehEconomyTrades.() -> Unit) {
        val tradeTable = BehEconomyTrades().apply(data)
        val target = tradeTable.build(tableName)

        target.fold({
            table = BehEconomyTrades.resolveRelative(it)
        }, {
            getMonsteraLogger(this.javaClass.name).warn("Equipment table not added!")
        })
    }

    @SerializedName("new_screen")
    @Expose
    var newScreen: Boolean? = null

    @SerializedName("persist_trades")
    @Expose
    var persistTrades: Boolean? = null

    @SerializedName("cured_discount")
    @Expose
    var curedDiscountData: MutableList<Number>? = null

    fun curedDiscount(vararg value: Number) {
        curedDiscountData = (curedDiscountData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("max_cured_discount")
    @Expose
    var maxCuredDiscountData: MutableList<Number>? = null

    fun maxCuredDiscount(vararg value: Number) {
        maxCuredDiscountData = (maxCuredDiscountData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Whether legacy trade data is converted into economy trade data.
     */
    @SerializedName("convert_trades_economy")
    @Expose
    var convertTradesEconomy: Boolean? = null

    /**
     * Additional demand discount applied while the player has Hero of the Village.
     */
    @SerializedName("hero_demand_discount")
    @Expose
    var heroDemandDiscount: Number? = null

    /**
     * Most negative nearby cured villager discount allowed by legacy pricing.
     */
    @SerializedName("max_nearby_cured_discount")
    @Expose
    var maxNearbyCuredDiscount: Number? = null

    /**
     * Nearby cured villager discount step applied by legacy pricing.
     */
    @SerializedName("nearby_cured_discount")
    @Expose
    var nearbyCuredDiscount: Number? = null

    /**
     * Whether interacting with this trader opens the trade screen.
     */
    @SerializedName("show_trade_screen")
    @Expose
    var showTradeScreen: Boolean? = null

    /**
     * Whether legacy price calculations are used instead of the newer pricing formula.
     */
    @SerializedName("use_legacy_price_formula")
    @Expose
    var useLegacyPriceFormula: Boolean? = null
}
