package com.joko.wp.settings;

import com.joko.wp.lib.gl.BaseWidgetProvider;

public class SettingsWidgetProvider extends BaseWidgetProvider
{
	@Override
	public Class<?> getIntentClass()
	{
		return SettingsActivity.class;
	}
}


//AppWidgetProvider {
//
//    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
//        final int N = appWidgetIds.length;
//
////        android.os.Debug.waitForDebugger();
//        
//        // Perform this loop procedure for each App Widget that belongs to this provider
//        for (int i=0; i<N; i++) {
//            int appWidgetId = appWidgetIds[i];
//
//            // Create an Intent to launch ExampleActivity
//            Class<?> settingsClass = Util.getSettingsClass();
//			Intent intent = new Intent(context, settingsClass);
//            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//            
//            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0/*, Intent.FLAG_ACTIVITY_NEW_TASK*/);
//
//            // Get the layout for the App Widget and attach an on-click listener to the button
//            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.appwidget);
//            views.setOnClickPendingIntent(R.id.widget_image, pendingIntent);
//
//            // Tell the AppWidgetManager to perform an update on the current App Widget
//            appWidgetManager.updateAppWidget(appWidgetId, views);
//        }
//    }
//}