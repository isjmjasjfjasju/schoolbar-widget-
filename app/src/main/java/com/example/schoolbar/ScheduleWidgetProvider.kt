package com.example.schoolbar
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
class ScheduleWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (id in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            views.setTextViewText(R.id.widgetDay, Schedule.getDayName(Schedule.getDayIndex()))
            views.setTextViewText(R.id.widgetInfo, Schedule.currentInfo())
            appWidgetManager.updateAppWidget(id, views)
        }
    }
}