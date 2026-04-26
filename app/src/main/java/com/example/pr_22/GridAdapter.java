package com.example.pr_22;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.Collections;

class GridAdapter extends BaseAdapter {

    private Context mContext;
    private enum Status {CELL_OPEN, CELL_CLOSE, CELL_DELETE}
    private ArrayList<Status> arrStatus;
    private Integer mCols, mRows;
    private ArrayList<String> arrPict;
    private String PictureCollection;
    private Resources mRes;
    private int cellSize; // размер стороны ячейки в пикселях
    public void checkOpenCells() {
        int first = arrStatus.indexOf(Status.CELL_OPEN);
        int second = arrStatus.lastIndexOf(Status.CELL_OPEN);
        if (first == second)
            return;
        if (arrPict.get(first).equals (arrPict.get(second)))
        {
            arrStatus.set(first, Status.CELL_DELETE);
            arrStatus.set(second, Status.CELL_DELETE);
        }
        else
        {
            arrStatus.set(first, Status.CELL_CLOSE);
            arrStatus.set(second, Status.CELL_CLOSE);
        }
        return;
    }

    public void openCell(int position) {
        if (arrStatus.get(position) != Status.CELL_DELETE)
            arrStatus.set(position, Status.CELL_OPEN);

        notifyDataSetChanged();
        return;
    }

    public boolean checkGameOver() {
        if (arrStatus.indexOf(Status.CELL_CLOSE) < 0)
            return true;
        return false;
    }
    public GridAdapter(Context context, int cols, int rows) {
        mContext = context;
        mCols = cols;
        mRows = rows;
        arrPict = new ArrayList<>();
        arrStatus = new ArrayList<>();

        PictureCollection = "animal";
        mRes = mContext.getResources();

        // ---- ВЫЧИСЛЯЕМ РАЗМЕР ЯЧЕЙКИ (квадрат) ----
        int screenWidth = mRes.getDisplayMetrics().widthPixels;
        float spacingDp = 2f; // должно совпадать с android:horizontalSpacing в XML (2dp)
        float spacingPx = spacingDp * mRes.getDisplayMetrics().density;
        cellSize = (int) ((screenWidth - spacingPx * (cols - 1)) / cols);

        makePictArray();
        closeAllCells();
    }

    private void closeAllCells() {
        arrStatus.clear();
        for (int i = 0; i < mCols * mRows; i++)
            arrStatus.add(Status.CELL_CLOSE);
    }

    private void makePictArray() {
        arrPict.clear();
        int totalPairs = (mCols * mRows) / 2;
        for (int i = 0; i < totalPairs; i++) {
            arrPict.add(PictureCollection + i);
            arrPict.add(PictureCollection + i);
        }
        Collections.shuffle(arrPict);
    }

    @Override
    public int getCount() {
        return mCols * mRows;
    }

    @Override
    public Object getItem(int position) {
        return arrPict.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView view;

        if (convertView == null) {
            view = new ImageView(mContext);
            // ---- ЗАДАЁМ ТОЧНЫЕ РАЗМЕРЫ ЯЧЕЙКИ ----
            view.setLayoutParams(new GridView.LayoutParams(cellSize, cellSize));
            view.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            view = (ImageView) convertView;
        }

        switch (arrStatus.get(position)) {
            case CELL_OPEN:
                String imageName = arrPict.get(position);
                int drawableId = mRes.getIdentifier(imageName, "drawable", mContext.getPackageName());
                if (drawableId == 0) {
                    // если картинка не найдена – ставим заглушку
                    view.setImageResource(android.R.drawable.ic_menu_gallery);
                } else {
                    view.setImageResource(drawableId);
                }
                break;
            case CELL_CLOSE:
                view.setImageResource(R.drawable.close);
                break;
            default: // CELL_DELETE или другое
                view.setImageResource(R.drawable.none);
                break;
        }

        return view;
    }
}