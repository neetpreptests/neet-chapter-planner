package com.neetplanner.app
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDate
class CountdownWidget : AppWidgetProvider() {
 override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
  val days = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), LocalDate.of(2027,5,2)).coerceAtLeast(0)
  ids.forEach { id ->
   val views = RemoteViews(context.packageName, R.layout.countdown_widget)
   views.setTextViewText(R.id.widget_days, "$days Days Left")
   manager.updateAppWidget(id, views)
  }
 }
}
