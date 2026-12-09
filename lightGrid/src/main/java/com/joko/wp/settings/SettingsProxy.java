package com.joko.wp.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class SettingsProxy extends Activity
{
	@Override
	public void onCreate(Bundle icicle)
	{
		super.onCreate(icicle);
		
		Intent intent = new Intent(this, SettingsActivity.class);
		startActivity(intent);
		finish();
	}
}
