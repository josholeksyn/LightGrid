/*
 * Copyright (C) 2009 Google Inc.
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package com.joko.wp.settings;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.graphics.Color;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.Preference.OnPreferenceClickListener;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import com.joko.lightgrid.R;
import com.joko.wp.lib.gl.ISettingsActivity;
import com.joko.wp.lib.gl.Util;
import com.joko.wp.settings.MyPrefEnums.PrefEnum;

public class SettingsActivity extends ISettingsActivity
{
 	@SuppressWarnings("deprecation")
	@Override
	protected void onCreate(Bundle icicle)
	{
		Util.floatWindow(this);
		
		super.onCreate(icicle);

		Preference pref = getPreferenceScreen().findPreference("SHARED_PREFS_SCREEN_COLOR_FREQ");
		if(pref != null)
		{
			pref.setOnPreferenceClickListener(new OnPreferenceClickListener() {
				public boolean onPreferenceClick(final Preference preference) {
					showFreqDialog();
					return false;
				}
			});
		}

		boolean iconsInstalled = UtilLightGrid.isIconPackageInstalled(this);
		
		pref = getPreferenceScreen().findPreference("SHARED_PREFS_USE_ICONS");
		if (pref != null && !iconsInstalled)
		{
			pref.setEnabled(false);
			pref.setSelectable(false);
			pref.setSummary("(PRO) Spruce up your grid with holiday-inspired icons!");
		}
	}

	@Override
	protected String[] getProPrefKeys()
	{
		return new String[]
		{
    		"SHARED_PREFS_BUY",
    		"PRO_SHARED_PREFS_SHAPE_TYPE",
    		"PRO_SHARED_PREFS_ICON_GRID_TYPE",
    		"PRO_SHARED_PREFS_OUTLINE_FREQUENCY",
    		"PRO_SHARED_PREFS_SIZE_PERC",
    		"PRO_SHARED_PREFS_RIPPLE_TYPE",
    		"PRO_SHARED_PREFS_RIPPLE_SIZE",
    		"PRO_SHARED_PREFS_TOUCH_TYPE",
    		"PRO_SHARED_PREFS_TOUCH_WAVE_SPEED",
    		"PRO_SHARED_PREFS_TOUCH_WAVE_DISTANCE",
    		"PRO_SHARED_PREFS_RANDOMIZE",
		};
	}

	@Override
	protected Class<?> getRandomizeActivityClass()
	{
		return RandomizeActivity.class;
	}

	@Override
	protected Class<?> getThemeManagerClass()
	{
		return ThemeManager.class;
	}

	@Override
	protected Class<?> getScreenShotActivity()
	{
		return ScreenShotActivity.class;
	}

	int[] colorItems={
			R.id.color_freq_0,
			R.id.color_freq_1,
			R.id.color_freq_2,
			R.id.color_freq_3,
			R.id.color_freq_4,
	};
	
	int numItems = colorItems.length;
	SeekBar[] bars = new SeekBar[numItems];
	int defaultProg = 50;

	protected void showFreqDialog()
	{
		new AlertDialog.Builder(this)
		.setIcon(android.R.drawable.ic_dialog_info)
		.setTitle("Choose Frequencies")
		.setView(getView())
		.setPositiveButton("Apply", new DialogInterface.OnClickListener()
		{
			@Override
			public void onClick(DialogInterface dialog, int which)
			{
				onApply();
			}
		})
		.setOnCancelListener(new DialogInterface.OnCancelListener()
		{
			@Override
			public void onCancel(DialogInterface dialog)
			{
				dialog.dismiss();
			}
		})
		.show();
	}
	private View getView()
	{
		LayoutInflater inflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
		View layout = inflater.inflate(R.layout.freq_layout, null);
		
		try
		{
			boolean useBack = mPrefs.getBoolean(PrefEnum.SHARED_PREFS_USE_BACKGROUND.name(), true);
			boolean force = mPrefs.getBoolean(PrefEnum.SHARED_PREFS_FORCE_BACKGROUND.name(), true);
			
			for (int i = 0; i < numItems; i++)
			{
				boolean used = false;
				View item = layout.findViewById(colorItems[i]);
				int itemProg = defaultProg;
				
				if(i != 0 || (useBack && !force))
				{
					String colorKey = "SHARED_PREFS_COLOR_";
					if(i == 0) colorKey += "BACK";
					else colorKey += i;
					used = getColor(item, mPrefs.getString(colorKey, "#000000"));
					itemProg = mPrefs.getInt("SHARED_PREFS_FREQ_" + i, defaultProg);
				}
				
				if(used)
				{
					SeekBar sb = (SeekBar)item.findViewById(R.id.freq_seekbar);
					sb.setProgress(itemProg);
					bars[i] = sb;
				}
				else
				{
					bars[i] = null;
					item.setVisibility(View.GONE);
				}
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		return layout;
	}

	public void onApply()
	{
		Editor sped = mPrefs.edit();

		sped.putBoolean("lockdown", true);
		sped.commit();
		
		for (int i = 0; i < numItems; i++)
		{
			int prog = defaultProg;
			SeekBar sb = bars[i];
			if(sb != null)
			{
				prog = sb.getProgress();
			}
			
			sped.putInt("SHARED_PREFS_FREQ_" + i, prog);
		}
		
		sped.commit();

		sped.putBoolean("lockdown", false);
		sped.commit();
	}

	public void onReset()
	{
		for (int i = 0; i < numItems; i++)
		{
			SeekBar sb = bars[i];
			if(sb != null)
			{
				sb.setProgress(defaultProg);
			}
		}
	}

    public boolean getColor(View view, String currentColorString)
    {
        // Set our custom views inside the layout
        final TextView myTextView = (TextView) view.findViewById(R.id.color_preference_widget);
        if (myTextView != null) {
        	
            String colorText = "";
            int colorInt = 0;
            
    		if(!currentColorString.substring(0, 1).equals("-"))
    		{
                try
				{
                    colorInt = Color.parseColor(currentColorString);
				} catch (Exception e)
				{
	                colorInt = Color.MAGENTA;
				}
    			colorText = "";
                
                myTextView.setText(colorText);
                myTextView.setBackgroundColor(colorInt);
                
                return true;
    		}
        }

        return false;
    }

	@Override
	protected Class<?> getIconProxyClass(String key)
	{
		Class<?> c = null;

		if(key.equals("ICON_PROXY_SETTINGS"))
		{
			c = SettingsProxy.class;
		}
		return c;
	}
}
