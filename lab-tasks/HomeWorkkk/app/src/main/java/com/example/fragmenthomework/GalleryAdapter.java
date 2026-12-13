package com.example.fragmenthomework;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

public class GalleryAdapter extends BaseAdapter {
    private Context mContext;
    private final Integer[] mThumbIds;
    private final int imageSizeInPx;

    // Helper method to convert DP to Pixels
    private int dpToPx(int dp) {
        DisplayMetrics metrics = mContext.getResources().getDisplayMetrics();
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, metrics);
    }

    // Accepts the context and the array of image resource IDs
    public GalleryAdapter(Context c, Integer[] imageIds) {
        mContext = c;
        mThumbIds = imageIds;
        // Calculate image size (e.g., 150dp) in pixels for consistent sizing across devices
        imageSizeInPx = dpToPx(150);
    }

    @Override
    public int getCount() {
        return mThumbIds.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    // Creates a new ImageView for each item referenced by the Adapter
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;
        if (convertView == null) {
            // If it's not recycled, initialize a new ImageView
            imageView = new ImageView(mContext);

            // Set layout parameters using the calculated pixel size (e.g., 150dp x 150dp)
            imageView.setLayoutParams(new GridView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, imageSizeInPx // Match width, fixed height for clarity
            ));

            // Use CENTER_CROP to ensure the image fills the area without losing aspect ratio
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8); // Increased padding for better separation
        } else {
            imageView = (ImageView) convertView;
        }

        // Set the image resource
        imageView.setImageResource(mThumbIds[position]);
        return imageView;
    }
}