// SPDX-License-Identifier: GPL-3.0-or-later

package dev.saios.panel;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;

/** SaiOS start picture: the S of the app icon draws itself, then breathes. */
final class BootAnimation {
    static final float INTRO = 1.8f;
    static final float WIDTH = 232, TOP = -150, BOTTOM = 74;

    private final Paint stroke = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path letter = new Path(), part = new Path();
    private final PathMeasure measure;

    BootAnimation() {
        letter.moveTo(67, 40);
        letter.cubicTo(62, 32, 42, 32, 42, 44);
        letter.cubicTo(42, 56, 67, 51, 67, 64);
        letter.cubicTo(67, 77, 45, 77, 40, 68);
        measure = new PathMeasure(letter, false);
        stroke.setStyle(Paint.Style.STROKE);
        stroke.setStrokeCap(Paint.Cap.ROUND);
        stroke.setStrokeWidth(9);
        stroke.setColor(0xFFFFFFFF);
    }

    void draw(Canvas c, float cx, float cy, float unit, float t) {
        float u = Math.max(0, Math.min(1, t / 1.4f));
        u = u * u * (3 - 2 * u);
        part.reset();
        measure.getSegment(0, measure.getLength() * u, part, true);
        float breath = t < INTRO ? 0 : 0.5f - 0.5f * (float) Math.cos((t - INTRO) * 2.2f);
        stroke.setAlpha(u == 0 ? 0 : (int) (255 * (1 - 0.25f * breath)));
        c.save();
        c.translate(cx, cy + (TOP + BOTTOM) / 2 * unit);
        c.scale(unit * 4, unit * 4);
        c.translate(-53.5f, -54.5f);
        c.drawPath(part, stroke);
        c.restore();
    }
}
