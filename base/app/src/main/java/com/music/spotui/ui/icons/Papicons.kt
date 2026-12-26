/*
 * Papicons - Open source icons by Association Papillon (https://icons.papillon.bzh/)
 * License: MIT (https://github.com/PapillonApp/Papicons/blob/master/LICENSE)
 * Copyright (c) 2025 Association Papillon
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 *
 * Papicons are integrated as functional UI icons for ECHON. Extension logos
 * and the ECHON app logo are kept unchanged.
 */
package com.music.spotui.ui.icons

import androidx.compose.ui.graphics.ImageVector
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.path.PathBuilders
import androidx.compose.ui.unit.dp

/**
 * Papicons functional UI icons for ECHON.
 *
 * All icons are drawn at 24x24 dp. They are provided as [ImageVector] so they
 * can be tinted like Material [Icons] and used in the same [Icon] composable:
 *
 * ```
 * Icon(imageVector = Papicons.Home, contentDescription = null, tint = AppText)
 * ```
 *
 * Papicons are MIT licensed. Credits are kept in this file header. Extension
 * logos and the ECHON app logo are not replaced by Papicons.
 */
object Papicons {
    private const val Viewport = 24f

    /** Home: house silhouette, used for the home navigation tab. */
    val Home = ImageVector(
        name = "Papicons.Home",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            moveTo(9.77051f, 4.4777f)
            cubicTo(10.9622f, 3.15367f, 13.0378f, 3.15367f, 14.2295f, 4.4777f)
            lineTo(18.7354f, 9.48356f)
            cubicTo(20.2381f, 11.1532f, 21.5955f, 13.0258f, 21.8867f, 15.2531f)
            cubicTo(21.9562f, 15.7851f, 22f, 16.371f, 22f, 17.0002f)
            cubicTo(22f, 18.297f, 21.8128f, 19.4069f, 21.6006f, 20.2492f)
            cubicTo(21.323f, 21.3511f, 20.2818f, 22.0002f, 19.1455f, 22.0002f)
            lineTo(15f, 22.0002f)
            lineTo(15f, 17.0002f)
            cubicTo(15f, 15.3433f, 13.6569f, 14.0002f, 12f, 14.0002f)
            cubicTo(10.3431f, 14.0002f, 9f, 15.3433f, 9f, 17.0002f)
            lineTo(9f, 22.0002f)
            lineTo(4.85449f, 22.0002f)
            cubicTo(3.71818f, 22.0002f, 2.677f, 21.3511f, 2.39941f, 20.2492f)
            cubicTo(2.18723f, 19.4069f, 2.00003f, 18.297f, 2f, 17.0002f)
            cubicTo(2f, 16.371f, 2.04376f, 15.7851f, 2.11328f, 15.2531f)
            cubicTo(2.40448f, 13.0258f, 3.76194f, 11.1532f, 5.26465f, 9.48356f)
            lineTo(9.77051f, 4.4777f)
            close()
        }
    )

    /** Search: magnifying glass, used for search actions. */
    val Search = ImageVector(
        name = "Papicons.Search",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            // Outer circle
            moveTo(10f, 3f)
            cubicTo(13.866f, 3f, 17f, 6.13401f, 17f, 10f)
            cubicTo(17f, 11.591f, 16.4674f, 13.0568f, 15.5732f, 14.2324f)
            lineTo(19.6514f, 17.7803f)
            cubicTo(20.9315f, 18.8943f, 20.1433f, 21f, 18.4463f, 21f)
            cubicTo(17.8908f, 20.9999f, 17.3649f, 20.7481f, 17.0166f, 20.3154f)
            lineTo(13.5625f, 16.0244f)
            cubicTo(12.5186f, 16.643f, 11.3013f, 17f, 10f, 17f)
            cubicTo(6.13401f, 17f, 3f, 13.866f, 3f, 10f)
            cubicTo(3f, 6.13401f, 6.13401f, 3f, 10f, 3f)
            close()
            // Inner circle
            moveTo(10f, 6f)
            cubicTo(7.79086f, 6f, 6f, 7.79086f, 6f, 10f)
            cubicTo(6f, 12.2091f, 7.79086f, 14f, 10f, 14f)
            cubicTo(12.2091f, 14f, 14f, 12.2091f, 14f, 10f)
            cubicTo(14f, 7.79086f, 12.2091f, 6f, 10f, 6f)
            close()
        }
    )

    /** Playlist: two stacked rectangles, used for playlist navigation. */
    val Playlist = ImageVector(
        name = "Papicons.Playlist",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            // Top rectangle
            moveTo(15.7998f, 4f)
            cubicTo(18.2511f, 4f, 19.4768f, 4.00025f, 20.2383f, 4.95215f)
            cubicTo(20.9998f, 5.90406f, 21f, 7.43593f, 21f, 10.5f)
            cubicTo(21f, 13.5641f, 20.9998f, 15.0959f, 20.2383f, 16.0479f)
            cubicTo(19.4768f, 16.9998f, 18.2511f, 17f, 15.7998f, 17f)
            lineTo(13.2002f, 17f)
            cubicTo(10.7489f, 17f, 9.52324f, 16.9998f, 8.76172f, 16.0479f)
            cubicTo(8.00024f, 15.0959f, 8f, 13.5641f, 8f, 10.5f)
            cubicTo(8f, 7.43593f, 8.00024f, 5.90406f, 8.76172f, 4.95215f)
            cubicTo(9.52324f, 4.00025f, 10.7489f, 4f, 13.2002f, 4f)
            lineTo(15.7998f, 4f)
            close()
            // Bottom circle detail
            moveTo(15.0234f, 8.76367f)
            cubicTo(13.6772f, 7.97837f, 13.0039f, 7.58572f, 12.502f, 7.87402f)
            cubicTo(12.0001f, 8.16234f, 12f, 8.94151f, 12f, 10.5f)
            cubicTo(12f, 12.0585f, 12.0001f, 12.8377f, 12.502f, 13.126f)
            cubicTo(13.0039f, 13.4143f, 13.6772f, 13.0216f, 15.0234f, 12.2363f)
            cubicTo(16.3514f, 11.4617f, 17.0156f, 11.0743f, 17.0156f, 10.5f)
            cubicTo(17.0156f, 9.92566f, 16.3514f, 9.53831f, 15.0234f, 8.76367f)
            close()
        }
    )

    /** Pause: two vertical bars, used for playback pause. */
    val Pause = ImageVector(
        name = "Papicons.Pause",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            moveTo(7.5f, 3f)
            cubicTo(9.9f, 3f, 10.5f, 3.8f, 10.5f, 6.2f)
            lineTo(10.5f, 17.8f)
            cubicTo(10.5f, 20.2f, 9.9f, 21f, 7.5f, 21f)
            cubicTo(5.1f, 21f, 4.5f, 20.2f, 4.5f, 17.8f)
            lineTo(4.5f, 6.2f)
            cubicTo(4.5f, 3.8f, 5.1f, 3f, 7.5f, 3f)
            close()
            moveTo(16.5f, 3f)
            cubicTo(18.9f, 3f, 19.5f, 3.8f, 19.5f, 6.2f)
            lineTo(19.5f, 17.8f)
            cubicTo(19.5f, 20.2f, 18.9f, 21f, 16.5f, 21f)
            cubicTo(14.1f, 21f, 13.5f, 20.2f, 13.5f, 17.8f)
            lineTo(13.5f, 6.2f)
            cubicTo(13.5f, 3.8f, 14.1f, 3f, 16.5f, 3f)
            close()
        }
    )

    /** Add: rounded square with plus sign, used for add actions. */
    val Add = ImageVector(
        name = "Papicons.Add",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            // Rounded square outline
            moveTo(12f, 2.99957f)
            cubicTo(12.5686f, 2.99965f, 13.111f, 3.21104f, 13.4853f, 3.58584f)
            cubicTo(13.8608f, 3.96074f, 14.038f, 4.46924f, 13.9998f, 4.99936f)
            cubicTo(13.9915f, 5.11586f, 13.9826f, 5.23295f, 13.9742f, 5.34946f)
            cubicTo(13.8544f, 7.02775f, 13.7349f, 8.70649f, 13.6152f, 10.3848f)
            cubicTo(15.2935f, 10.2651f, 16.9722f, 10.1456f, 18.6505f, 10.0258f)
            cubicTo(18.767f, 10.0174f, 18.8841f, 10.0085f, 19.0006f, 10.0002f)
            cubicTo(19.5308f, 9.96198f, 20.0393f, 10.1392f, 20.4142f, 10.5147f)
            cubicTo(20.789f, 10.889f, 21.0003f, 11.4314f, 21.0004f, 12f)
            cubicTo(21.0003f, 12.5687f, 20.7898f, 13.1117f, 20.4149f, 13.486f)
            cubicTo(20.0399f, 13.8617f, 19.5303f, 14.0388f, 19f, 14.0005f)
            cubicTo(18.8836f, 13.9922f, 18.7669f, 13.9839f, 18.6505f, 13.9756f)
            cubicTo(16.9723f, 13.8557f, 15.2935f, 13.7351f, 13.6152f, 13.6152f)
            cubicTo(13.7351f, 15.2935f, 13.8557f, 16.9723f, 13.9756f, 18.6505f)
            cubicTo(13.9839f, 18.7669f, 13.9922f, 18.8836f, 14.0005f, 18.9999f)
            cubicTo(14.0388f, 19.5302f, 13.8617f, 20.0398f, 13.486f, 20.4148f)
            cubicTo(13.1117f, 20.7898f, 12.5687f, 21.0003f, 12f, 21.0004f)
            cubicTo(11.4314f, 21.0003f, 10.889f, 20.789f, 10.5147f, 20.4141f)
            cubicTo(10.1392f, 20.0392f, 9.96199f, 19.5308f, 10.0002f, 19.0006f)
            cubicTo(10.0085f, 18.8841f, 10.0174f, 18.767f, 10.0258f, 18.6505f)
            cubicTo(10.1457f, 16.972f, 10.2658f, 15.2931f, 10.3855f, 13.6145f)
            cubicTo(8.70696f, 13.7342f, 7.02801f, 13.8543f, 5.34948f, 13.9742f)
            cubicTo(5.23297f, 13.9826f, 5.11588f, 13.9915f, 4.99937f, 13.9998f)
            cubicTo(4.46926f, 14.038f, 3.96076f, 13.8608f, 3.58585f, 13.4853f)
            cubicTo(3.21105f, 13.111f, 2.99966f, 12.5686f, 2.99959f, 12f)
            cubicTo(2.99967f, 11.4313f, 3.21024f, 10.8883f, 3.58516f, 10.514f)
            cubicTo(3.96015f, 10.1383f, 4.46976f, 9.96121f, 5.00006f, 9.99952f)
            cubicTo(5.11641f, 10.0078f, 5.23313f, 10.0161f, 5.34948f, 10.0244f)
            cubicTo(7.02746f, 10.1442f, 8.70607f, 10.2642f, 10.3842f, 10.3841f)
            cubicTo(10.2642f, 8.70605f, 10.1442f, 7.02744f, 10.0244f, 5.34946f)
            cubicTo(10.0161f, 5.23311f, 10.0078f, 5.1164f, 9.99953f, 5.00005f)
            cubicTo(9.96122f, 4.46974f, 10.1383f, 3.96014f, 10.514f, 3.58515f)
            cubicTo(10.8883f, 3.21023f, 11.4313f, 2.99965f, 12f, 2.99957f)
            close()
            // Plus sign vertical bar
            moveTo(12f, 7f)
            lineTo(12f, 17f)
            // Plus sign horizontal bar
            moveTo(7f, 12f)
            lineTo(17f, 12f)
        }
    )

    /** Download: downward arrow with tray, used for download actions. */
    val Download = ImageVector(
        name = "Papicons.Download",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            // Arrow head and shaft
            moveTo(13.483f, 10.896f)
            lineTo(13.711f, 6.237f)
            cubicTo(13.745f, 5.544f, 13.905f, 4.567f, 13.626f, 3.928f)
            cubicTo(12.999f, 2.496f, 10.808f, 2.528f, 10.162f, 3.928f)
            cubicTo(9.881f, 4.537f, 10.044f, 5.577f, 10.076f, 6.239f)
            lineTo(10.294f, 10.673f)
            lineTo(8.773f, 9.152f)
            cubicTo(8.369f, 8.748f, 7.997f, 8.252f, 7.427f, 8.088f)
            cubicTo(6.381f, 7.787f, 5.333f, 8.773f, 5.566f, 9.833f)
            cubicTo(5.716f, 10.514f, 6.362f, 10.983f, 6.833f, 11.454f)
            lineTo(10.090f, 14.712f)
            cubicTo(10.627f, 15.249f, 11.151f, 16f, 11.99f, 16f)
            cubicTo(12.7f, 16f, 13.109f, 15.513f, 13.574f, 15.048f)
            lineTo(15.83f, 12.789f)
            lineTo(17.566f, 11.051f)
            cubicTo(18.082f, 10.535f, 18.558f, 10.137f, 18.45f, 9.334f)
            cubicTo(18.322f, 8.383f, 17.302f, 7.79f, 16.41f, 8.142f)
            cubicTo(15.959f, 8.32f, 15.641f, 8.742f, 15.307f, 9.075f)
            lineTo(13.483f, 10.896f)
            close()
            // Tray base
            moveTo(18.888f, 20.949f)
            cubicTo(20.184f, 20.645f, 20.375f, 18.849f, 19.25f, 18.201f)
            cubicTo(18.794f, 17.938f, 18.264f, 18f, 17.759f, 18f)
            lineTo(15.287f, 18.001f)
            lineTo(8.368f, 18.002f)
            lineTo(6.391f, 18.003f)
            cubicTo(5.976f, 18.003f, 5.517f, 17.943f, 5.112f, 18.051f)
            cubicTo(3.858f, 18.386f, 3.577f, 20.169f, 4.75f, 20.799f)
            cubicTo(5.218f, 21.05f, 5.725f, 21f, 6.241f, 21f)
            lineTo(8.713f, 20.999f)
            lineTo(15.632f, 20.998f)
            cubicTo(16.282f, 20.998f, 18.4f, 21.063f, 18.888f, 20.949f)
            close()
        }
    )

    /** Menu: three vertically stacked dots, used for overflow menus. */
    val Menu = ImageVector(
        name = "Papicons.Menu",
        defaultWidth = Viewport.dp,
        defaultHeight = Viewport.dp,
        viewportWidth = Viewport,
        viewportHeight = Viewport,
        path = PathBuilders.buildPath {
            moveTo(12f, 17f)
            cubicTo(14.4721f, 17f, 15.2628f, 17.0428f, 16.4287f, 17.085f)
            cubicTo(17.5426f, 17.1253f, 19f, 17.3855f, 19f, 18.5f)
            cubicTo(19f, 19.6145f, 17.5426f, 19.8747f, 16.4287f, 19.915f)
            cubicTo(15.2628f, 19.9572f, 14.4721f, 20f, 12f, 20f)
            cubicTo(9.52788f, 20f, 8.73718f, 19.9572f, 7.57129f, 19.915f)
            cubicTo(6.45743f, 19.8747f, 5f, 19.6145f, 5f, 18.5f)
            cubicTo(5f, 17.3855f, 6.45743f, 17.1253f, 7.57129f, 17.085f)
            cubicTo(8.73718f, 17.0428f, 9.52788f, 17f, 12f, 17f)
            close()
            moveTo(12f, 11f)
            cubicTo(14.4721f, 11f, 14.2628f, 11.0428f, 15.4287f, 11.085f)
            cubicTo(16.5426f, 11.1253f, 18f, 11.3855f, 18f, 12.5f)
            cubicTo(18f, 13.6145f, 16.5426f, 13.8747f, 15.4287f, 13.915f)
            cubicTo(14.2628f, 13.9572f, 14.4721f, 14f, 12f, 14f)
            cubicTo(9.52788f, 14f, 9.73718f, 13.9572f, 8.57129f, 13.915f)
            cubicTo(7.45743f, 13.8747f, 6f, 13.6145f, 6f, 12.5f)
            cubicTo(6f, 11.3855f, 7.45743f, 11.1253f, 8.57129f, 11.085f)
            cubicTo(9.73718f, 11.0428f, 9.52788f, 11f, 12f, 11f)
            close()
            moveTo(12f, 5f)
            cubicTo(14.4721f, 5f, 16.2628f, 5.04283f, 17.4287f, 5.08496f)
            cubicTo(18.5426f, 5.12527f, 20f, 5.38551f, 20f, 6.5f)
            cubicTo(20f, 7.61449f, 18.5426f, 7.87473f, 17.4287f, 7.91504f)
            cubicTo(16.2628f, 7.95717f, 14.4721f, 8f, 12f, 8f)
            cubicTo(9.52788f, 8f, 7.73718f, 7.95717f, 6.57129f, 7.91504f)
            cubicTo(5.45743f, 7.87473f, 4f, 7.61449f, 4f, 6.5f)
            cubicTo(4f, 5.38551f, 5.45743f, 5.12527f, 6.57129f, 5.08496f)
            cubicTo(7.73718f, 5.04283f, 9.52788f, 5f, 12f, 5f)
            close()
        }
    )
}
