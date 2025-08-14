/**
 * prsw_craft_a_minimal.kt
 * 
 * A minimalist mobile app tracker
 * 
 * Features:
 *  - Track app usage time
 *  - Display top 5 most used apps
 *  - Provide app usage insights
 * 
 * Author: [Your Name]
 * Date: [Current Date]
 */

package com.craft.app.tracker

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import kotlinx.android.synthetic.main.activity_main.*

class AppTracker : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var appUsageList: MutableList<AppUsage>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DBHelper(this)
        appUsageList = dbHelper.getAppUsageList()

        // Initialize app usage tracking
        initAppUsageTracking()

        // Display top 5 most used apps
        displayTopApps()

        // Provide app usage insights
        provideInsights()
    }

    private fun initAppUsageTracking() {
        // Start a thread to track app usage in the background
        Thread {
            Looper.prepare()
            val handler = Handler()
            handler.post {
                // Use the PackageManager to get the current foreground app
                val foregroundApp = getForegroundApp()
                // Update app usage time in the database
                dbHelper.updateAppUsage(foregroundApp)
            }
            Looper.loop()
        }.start()
    }

    private fun displayTopApps() {
        // Get the top 5 most used apps from the database
        val topApps = dbHelper.getTopApps(5)
        // Display the apps in a ListView
        top_apps_list.adapter = AppListAdapter(topApps)
    }

    private fun provideInsights() {
        // Get the total app usage time from the database
        val totalUsageTime = dbHelper.getTotalUsageTime()
        // Display the insights in a TextView
        app_insights_text.text = "You've spent $totalUsageTime hours on your phone today."
    }

    private fun getForegroundApp(): String {
        // Use the ActivityManager to get the current foreground app
        val am = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val foregroundApp = am.getRunningTasks(1)[0].topActivity.packageName
        return foregroundApp
    }
}

class DBHelper(private val context: Context) {
    private val dbName = "app_tracker.db"
    private val dbVersion = 1

    private val dbHelper = DbHelper(context, dbName, null, dbVersion)

    fun getAppUsageList(): MutableList<AppUsage> {
        // Return the list of app usage from the database
    }

    fun updateAppUsage(app: String) {
        // Update the app usage time in the database
    }

    fun getTopApps(limit: Int): MutableList<AppUsage> {
        // Return the top N most used apps from the database
    }

    fun getTotalUsageTime(): String {
        // Return the total app usage time from the database
    }
}

data class AppUsage(val packageName: String, val usageTime: Long)

class AppListAdapter(private val apps: MutableList<AppUsage>) : BaseAdapter() {
    override fun getCount(): Int {
        return apps.size
    }

    override fun getItem(position: Int): Any {
        return apps[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        // Create a View for each app in the list
    }
}