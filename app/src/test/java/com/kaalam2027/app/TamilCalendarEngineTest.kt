package com.kaalam2027.app

import com.kaalam2027.app.engine.TamilCalendarEngine
import com.kaalam2027.app.model.WeatherAlertLevel
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class TamilCalendarEngineTest {
    @Test
    fun verify2027SolarMonthStarts() {
        assertEquals(LocalDate.of(2027, 1, 15), TamilCalendarEngine.resolve2027MonthStart(1))
        assertEquals(LocalDate.of(2027, 4, 14), TamilCalendarEngine.resolve2027MonthStart(4))
        assertEquals(LocalDate.of(2027, 6, 16), TamilCalendarEngine.resolve2027MonthStart(6))
    }

    @Test
    fun verifyTamilYearTransition() {
        assertEquals("பராபவ", TamilCalendarEngine.calculateTamilDate(LocalDate.of(2027, 4, 13)).tamilYearTa)
        assertEquals("பிலவங்க", TamilCalendarEngine.calculateTamilDate(LocalDate.of(2027, 4, 14)).tamilYearTa)
    }

    @Test
    fun verifyImdAlertThresholds() {
        assertEquals(WeatherAlertLevel.NONE, TamilCalendarEngine.imdAlertFromRainfallMm(40.0))
        assertEquals(WeatherAlertLevel.YELLOW, TamilCalendarEngine.imdAlertFromRainfallMm(80.0))
        assertEquals(WeatherAlertLevel.ORANGE, TamilCalendarEngine.imdAlertFromRainfallMm(130.0))
        assertEquals(WeatherAlertLevel.RED, TamilCalendarEngine.imdAlertFromRainfallMm(220.0))
    }
}
