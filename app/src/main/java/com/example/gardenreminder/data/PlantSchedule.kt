package com.example.gardenreminder.data

import java.util.Calendar

object PlantSchedule {

    fun getPredefinedTasks(): List<GardenTask> {
        val tasks = mutableListOf<GardenTask>()

        fun millisFor(month: Int, day: Int = 1): Long {
            val c = Calendar.getInstance()
            c.set(Calendar.MONTH, month)
            c.set(Calendar.DAY_OF_MONTH, day)
            c.set(Calendar.HOUR_OF_DAY, 9)
            c.set(Calendar.MINUTE, 0)
            c.set(Calendar.SECOND, 0)
            c.set(Calendar.MILLISECOND, 0)
            return c.timeInMillis
        }

        // Wisteria
        tasks += GardenTask("Wisteria", "Snoeien (winter)", "Snoeien", millisFor(Calendar.FEBRUARY, 15), 365, "Zijscheuten terugsnoeien.", false)
        tasks += GardenTask("Wisteria", "Snoeien (zomer)", "Snoeien", millisFor(Calendar.JULY, 15), 365, "Lange ranken inkorten.", false)

        // Lavender
        tasks += GardenTask("Lavendel", "Bloemen oogsten", "Oogst", millisFor(Calendar.JULY, 1), 365, "Snij stelen bij opening.", false)
        tasks += GardenTask("Lavendel", "Snoeien na bloei", "Snoeien", millisFor(Calendar.SEPTEMBER, 1), 365, "Licht snoeien, niet in oud hout.", false)

        // Grapes
        tasks += GardenTask("Druiven", "Snoeien (winter)", "Snoeien", millisFor(Calendar.JANUARY, 20), 365, "Voor sapstroom snoeien.", false)
        tasks += GardenTask("Druiven", "Snoeien (zomer)", "Snoeien", millisFor(Calendar.JULY, 10), 365, "Overtollige scheuten weg.", false)
        tasks += GardenTask("Druiven", "Oogst", "Oogst", millisFor(Calendar.SEPTEMBER, 15), 365, "Plukken bij rijpheid.", false)

        // Roses
        tasks += GardenTask("Rozen", "Voorjaarssnoei", "Snoeien", millisFor(Calendar.MARCH, 15), 365, "Vorm en sterke takken.", false)
        tasks += GardenTask("Rozen", "Bemesten", "Bemesten", millisFor(Calendar.APRIL, 10), 365, "Gebalanceerde rozenmest.", false)

        // Tomatoes
        tasks += GardenTask("Tomaten", "Zaaien binnenshuis", "Zaaien", millisFor(Calendar.MARCH, 1), 365, "Warm en licht.", false)
        tasks += GardenTask("Tomaten", "Uitplanten", "Planten", millisFor(Calendar.MAY, 20), 365, "Na kans op vorst.", false)
        tasks += GardenTask("Tomaten", "Oogst", "Oogst", millisFor(Calendar.JULY, 15), 365, "Regelmatig plukken.", false)

        // Boerenhortensia
        tasks += GardenTask("Boerenhortensia", "Snoeien licht", "Snoeien", millisFor(Calendar.MARCH, 10), 365, "Dode bloemen weg; niet te diep.", false)
        tasks += GardenTask("Boerenhortensia", "Bemesten", "Bemesten", millisFor(Calendar.APRIL, 10), 365, "Hortensia-mest gebruiken.", false)

        // Sering
        tasks += GardenTask("Sering", "Bemesten", "Bemesten", millisFor(Calendar.MARCH, 15), 365, "Licht bemesten in voorjaar.", false)
        tasks += GardenTask("Sering", "Snoeien na bloei", "Snoeien", millisFor(Calendar.JUNE, 20), 365, "Direct na bloei snoeien.", false)

        return tasks
    }
}
