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
 * Generated from the SVG sources in the repository's icons/ directory (the
 * upstream Papicons set, https://github.com/PapillonApp/Papicons). The icons
 * are used as functional UI icons in ECHON. Extension logos and the ECHON app
 * logo are not replaced by Papicons.
 */
package com.music.spotui.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Papicons functional UI icons for ECHON.
 *
 * Every icon is a 24x24dp [ImageVector] (a few keep the upstream 24x25 artboard) and can be
 * tinted like Material icons:
 *
 * ```
 * Icon(imageVector = Papicons.Home, contentDescription = null, tint = AppText)
 * ```
 *
 * Papicons are MIT licensed; the licence and credit are kept in this file's header and in
 * `THIRD_PARTY_NOTICES.md`. Extension logos and the ECHON app logo are not replaced.
 */
object Papicons {
    private fun icon(
        name: String,
        width: Float = 24f,
        height: Float = 24f,
        viewportWidth: Float = 24f,
        viewportHeight: Float = 24f,
        block: ImageVector.Builder.() -> Unit,
    ): ImageVector =
        ImageVector.Builder(
            name = "Papicons.$name",
            defaultWidth = width.dp,
            defaultHeight = height.dp,
            viewportWidth = viewportWidth,
            viewportHeight = viewportHeight,
        ).apply(block).build()
    private var _accessibility: ImageVector? = null
    private var _add: ImageVector? = null
    private var _alertcircle: ImageVector? = null
    private var _alerttriangle: ImageVector? = null
    private var _alert: ImageVector? = null
    private var _apple: ImageVector? = null
    private var _archive: ImageVector? = null
    private var _arrowdownbox: ImageVector? = null
    private var _arrowdown: ImageVector? = null
    private var _arrowleftbox: ImageVector? = null
    private var _arrowleftdownbox: ImageVector? = null
    private var _arrowleftdown: ImageVector? = null
    private var _arrowleftupbox: ImageVector? = null
    private var _arrowleftup: ImageVector? = null
    private var _arrowleft: ImageVector? = null
    private var _arrowrightbox: ImageVector? = null
    private var _arrowrightdownbox: ImageVector? = null
    private var _arrowrightdown: ImageVector? = null
    private var _arrowrightupbox: ImageVector? = null
    private var _arrowrightup: ImageVector? = null
    private var _arrowright: ImageVector? = null
    private var _arrowupbox: ImageVector? = null
    private var _arrowup: ImageVector? = null
    private var _bag: ImageVector? = null
    private var _belloff: ImageVector? = null
    private var _bell: ImageVector? = null
    private var _bold: ImageVector? = null
    private var _bolt: ImageVector? = null
    private var _bookmark: ImageVector? = null
    private var _books: ImageVector? = null
    private var _bus: ImageVector? = null
    private var _butterfly: ImageVector? = null
    private var _calendar: ImageVector? = null
    private var _camera: ImageVector? = null
    private var _car: ImageVector? = null
    private var _card: ImageVector? = null
    private var _chair: ImageVector? = null
    private var _checkcircle: ImageVector? = null
    private var _check: ImageVector? = null
    private var _chevrondown: ImageVector? = null
    private var _chevronleft: ImageVector? = null
    private var _chevronright: ImageVector? = null
    private var _chevronup: ImageVector? = null
    private var _clock: ImageVector? = null
    private var _cloudsending: ImageVector? = null
    private var _cloud: ImageVector? = null
    private var _code: ImageVector? = null
    private var _coefficient: ImageVector? = null
    private var _colortheme: ImageVector? = null
    private var _compass: ImageVector? = null
    private var _copy: ImageVector? = null
    private var _crosscircle: ImageVector? = null
    private var _cross: ImageVector? = null
    private var _crown: ImageVector? = null
    private var _cutlery: ImageVector? = null
    private var _dotlist: ImageVector? = null
    private var _dotshorizontal: ImageVector? = null
    private var _dotsvertical: ImageVector? = null
    private var _download: ImageVector? = null
    private var _ecoledirecte: ImageVector? = null
    private var _emoji: ImageVector? = null
    private var _externallink: ImageVector? = null
    private var _eyeoff: ImageVector? = null
    private var _eye: ImageVector? = null
    private var _filter: ImageVector? = null
    private var _folder: ImageVector? = null
    private var _font: ImageVector? = null
    private var _gallery: ImageVector? = null
    private var _gears: ImageVector? = null
    private var _ghost: ImageVector? = null
    private var _globecross: ImageVector? = null
    private var _globe: ImageVector? = null
    private var _grades: ImageVector? = null
    private var _graduationhat: ImageVector? = null
    private var _grid: ImageVector? = null
    private var _heart: ImageVector? = null
    private var _helpcircle: ImageVector? = null
    private var _home2: ImageVector? = null
    private var _home: ImageVector? = null
    private var _horizontalvideo: ImageVector? = null
    private var _infobox: ImageVector? = null
    private var _info: ImageVector? = null
    private var _lightbulb: ImageVector? = null
    private var _link: ImageVector? = null
    private var _list: ImageVector? = null
    private var _lock: ImageVector? = null
    private var _login: ImageVector? = null
    private var _logout: ImageVector? = null
    private var _mail: ImageVector? = null
    private var _mappin: ImageVector? = null
    private var _menu: ImageVector? = null
    private var _metro: ImageVector? = null
    private var _minus: ImageVector? = null
    private var _moon: ImageVector? = null
    private var _multiplesscreens: ImageVector? = null
    private var _newspaper: ImageVector? = null
    private var _palette: ImageVector? = null
    private var _paper: ImageVector? = null
    private var _papillonapp: ImageVector? = null
    private var _papillonicon: ImageVector? = null
    private var _password: ImageVector? = null
    private var _pause: ImageVector? = null
    private var _penalt: ImageVector? = null
    private var _pen: ImageVector? = null
    private var _phone: ImageVector? = null
    private var _pie: ImageVector? = null
    private var _piggybank: ImageVector? = null
    private var _pillar: ImageVector? = null
    private var _placeholder: ImageVector? = null
    private var _play: ImageVector? = null
    private var _playlist: ImageVector? = null
    private var _plus: ImageVector? = null
    private var _privatepapillonapp: ImageVector? = null
    private var _privatepapillonicon: ImageVector? = null
    private var _pronote: ImageVector? = null
    private var _qrcode: ImageVector? = null
    private var _screensharing: ImageVector? = null
    private var _search: ImageVector? = null
    private var _sidebar: ImageVector? = null
    private var _skolengo: ImageVector? = null
    private var _sparkles: ImageVector? = null
    private var _star: ImageVector? = null
    private var _stop: ImageVector? = null
    private var _sun: ImageVector? = null
    private var _sunrise: ImageVector? = null
    private var _tag: ImageVector? = null
    private var _tasks: ImageVector? = null
    private var _textbubble2: ImageVector? = null
    private var _textbubble: ImageVector? = null
    private var _trash: ImageVector? = null
    private var _trending: ImageVector? = null
    private var _underline: ImageVector? = null
    private var _unlock: ImageVector? = null
    private var _upload: ImageVector? = null
    private var _usercross: ImageVector? = null
    private var _user: ImageVector? = null
    private var _users: ImageVector? = null
    private var _verticalgrid: ImageVector? = null
    private var _verticalvideo: ImageVector? = null
    private var _video: ImageVector? = null
    private var _volumecross: ImageVector? = null
    private var _volumehalf: ImageVector? = null
    private var _volumeno: ImageVector? = null
    private var _volume: ImageVector? = null
    private var _walk: ImageVector? = null
    private var _wifi: ImageVector? = null

    /** `accessibility.svg` */
    val Accessibility: ImageVector
        get() = _accessibility ?: icon("Accessibility") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15f, 6f)
                curveTo(15f, 7.65685f, 13.6569f, 9f, 12f, 9f)
                curveTo(10.3432f, 9f, 9.00003f, 7.65685f, 9.00003f, 6f)
                curveTo(9.00003f, 4.34315f, 10.3432f, 3f, 12f, 3f)
                curveTo(13.6569f, 3f, 15f, 4.34315f, 15f, 6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.97086f, 20.0584f)
                curveTo(6.52483f, 20.9504f, 7.17351f, 22f, 8.17086f, 22f)
                curveTo(8.67904f, 22f, 9.1436f, 21.7129f, 9.37086f, 21.2584f)
                lineTo(10.5528f, 18.8944f)
                curveTo(10.8269f, 18.3463f, 11.3872f, 18f, 12f, 18f)
                curveTo(12.6129f, 18f, 13.1731f, 18.3463f, 13.4472f, 18.8944f)
                lineTo(14.6292f, 21.2584f)
                curveTo(14.8565f, 21.7129f, 15.321f, 22f, 15.8292f, 22f)
                curveTo(16.8265f, 22f, 17.4752f, 20.9504f, 17.0292f, 20.0584f)
                lineTo(14.6833f, 15.3666f)
                curveTo(14.3694f, 14.7387f, 14.8259f, 14f, 15.5279f, 14f)
                curveTo(15.8251f, 14f, 16.105f, 14.1399f, 16.2833f, 14.3777f)
                lineTo(17.6029f, 16.1371f)
                curveTo(17.8529f, 16.4705f, 18.2453f, 16.6667f, 18.6619f, 16.6667f)
                curveTo(19.6909f, 16.6667f, 20.3265f, 15.5441f, 19.7971f, 14.6618f)
                lineTo(18.2867f, 12.1444f)
                curveTo(17.5422f, 10.9037f, 16.0129f, 10.3847f, 14.5984f, 10.6896f)
                curveTo(13.7957f, 10.8625f, 12.8807f, 11f, 12f, 11f)
                curveTo(11.1193f, 11f, 10.2044f, 10.8625f, 9.40167f, 10.6896f)
                curveTo(7.98715f, 10.3847f, 6.45783f, 10.9037f, 5.71336f, 12.1444f)
                lineTo(4.20296f, 14.6618f)
                curveTo(3.67355f, 15.5441f, 4.30913f, 16.6667f, 5.33812f, 16.6667f)
                curveTo(5.7548f, 16.6667f, 6.14716f, 16.4705f, 6.39716f, 16.1371f)
                lineTo(7.71674f, 14.3777f)
                curveTo(7.89507f, 14.1399f, 8.17494f, 14f, 8.47216f, 14f)
                curveTo(9.17411f, 14f, 9.63066f, 14.7387f, 9.31674f, 15.3666f)
                lineTo(6.97086f, 20.0584f)
                close()
            }
        }.also { _accessibility = it }

    /** `add.svg` */
    val Add: ImageVector
        get() = _add ?: icon("Add") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.4142f, 10.5147f)
                curveTo(20.789f, 10.889f, 21.0003f, 11.4314f, 21.0004f, 12f)
                curveTo(21.0003f, 12.5687f, 20.7898f, 13.1117f, 20.4149f, 13.486f)
                curveTo(20.0399f, 13.8617f, 19.5303f, 14.0388f, 19f, 14.0005f)
                curveTo(18.8836f, 13.9922f, 18.7669f, 13.9839f, 18.6505f, 13.9756f)
                curveTo(16.9723f, 13.8557f, 15.2935f, 13.7351f, 13.6152f, 13.6152f)
                curveTo(13.7351f, 15.2935f, 13.8557f, 16.9723f, 13.9756f, 18.6505f)
                curveTo(13.9839f, 18.7669f, 13.9922f, 18.8836f, 14.0005f, 18.9999f)
                curveTo(14.0388f, 19.5302f, 13.8617f, 20.0398f, 13.486f, 20.4148f)
                curveTo(13.1117f, 20.7898f, 12.5687f, 21.0003f, 12f, 21.0004f)
                curveTo(11.4314f, 21.0003f, 10.889f, 20.789f, 10.5147f, 20.4141f)
                curveTo(10.1392f, 20.0392f, 9.96199f, 19.5308f, 10.0002f, 19.0006f)
                curveTo(10.0085f, 18.8841f, 10.0174f, 18.767f, 10.0258f, 18.6505f)
                curveTo(10.1457f, 16.972f, 10.2658f, 15.2931f, 10.3855f, 13.6145f)
                curveTo(8.70696f, 13.7342f, 7.02801f, 13.8543f, 5.34948f, 13.9742f)
                curveTo(5.23297f, 13.9826f, 5.11588f, 13.9915f, 4.99937f, 13.9998f)
                curveTo(4.46926f, 14.038f, 3.96076f, 13.8608f, 3.58585f, 13.4853f)
                curveTo(3.21105f, 13.111f, 2.99966f, 12.5686f, 2.99959f, 12f)
                curveTo(2.99967f, 11.4313f, 3.21024f, 10.8883f, 3.58516f, 10.514f)
                curveTo(3.96015f, 10.1383f, 4.46976f, 9.96121f, 5.00006f, 9.99952f)
                curveTo(5.11641f, 10.0078f, 5.23313f, 10.0161f, 5.34948f, 10.0244f)
                curveTo(7.02746f, 10.1442f, 8.70607f, 10.2642f, 10.3842f, 10.3841f)
                curveTo(10.2642f, 8.70605f, 10.1442f, 7.02744f, 10.0244f, 5.34946f)
                curveTo(10.0161f, 5.23311f, 10.0078f, 5.1164f, 9.99953f, 5.00005f)
                curveTo(9.96122f, 4.46974f, 10.1383f, 3.96014f, 10.514f, 3.58515f)
                curveTo(10.8883f, 3.21023f, 11.4313f, 2.99965f, 12f, 2.99957f)
                curveTo(12.5686f, 2.99965f, 13.111f, 3.21104f, 13.4853f, 3.58584f)
                curveTo(13.8608f, 3.96074f, 14.038f, 4.46924f, 13.9998f, 4.99936f)
                curveTo(13.9915f, 5.11586f, 13.9826f, 5.23295f, 13.9742f, 5.34946f)
                curveTo(13.8544f, 7.02775f, 13.7349f, 8.70649f, 13.6152f, 10.3848f)
                curveTo(15.2935f, 10.2651f, 16.9722f, 10.1456f, 18.6505f, 10.0258f)
                curveTo(18.767f, 10.0174f, 18.8841f, 10.0085f, 19.0006f, 10.0002f)
                curveTo(19.5308f, 9.96198f, 20.0393f, 10.1392f, 20.4142f, 10.5147f)
                close()
            }
        }.also { _add = it }

    /** `alert-circle.svg` */
    val AlertCircle: ImageVector
        get() = _alertcircle ?: icon("AlertCircle") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.00046f)
                curveTo(16.9706f, 3.00046f, 21f, 7.02989f, 21f, 12.0005f)
                curveTo(20.9998f, 16.9708f, 16.9704f, 21.0005f, 12f, 21.0005f)
                curveTo(7.02959f, 21.0005f, 3.00024f, 16.9708f, 3f, 12.0005f)
                curveTo(3f, 7.02989f, 7.02944f, 3.00046f, 12f, 3.00046f)
                close()
                moveTo(12f, 14.8696f)
                curveTo(11.1358f, 14.8699f, 10.4356f, 15.5708f, 10.4355f, 16.435f)
                curveTo(10.4358f, 17.2991f, 11.1359f, 18.0002f, 12f, 18.0005f)
                curveTo(12.8643f, 18.0005f, 13.5652f, 17.2993f, 13.5654f, 16.435f)
                curveTo(13.5653f, 15.5707f, 12.8644f, 14.8696f, 12f, 14.8696f)
                close()
                moveTo(12f, 6.00046f)
                curveTo(10.6931f, 6.00079f, 9.74962f, 7.25155f, 10.1084f, 8.50827f)
                lineTo(11.335f, 12.8032f)
                curveTo(11.4199f, 13.0998f, 11.6915f, 13.3049f, 12f, 13.3051f)
                curveTo(12.3086f, 13.3051f, 12.58f, 13.0998f, 12.665f, 12.8032f)
                lineTo(13.8926f, 8.50827f)
                curveTo(14.2514f, 7.25141f, 13.3072f, 6.00046f, 12f, 6.00046f)
                close()
            }
        }.also { _alertcircle = it }

    /** `alert-triangle.svg` */
    val AlertTriangle: ImageVector
        get() = _alerttriangle ?: icon("AlertTriangle") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(10.9459f, 3.12103f)
                curveTo(11.6143f, 2.81016f, 12.3858f, 2.81016f, 13.0543f, 3.12103f)
                curveTo(13.8218f, 3.47802f, 14.3959f, 4.57359f, 15.5435f, 6.76459f)
                lineTo(19.9322f, 15.1435f)
                curveTo(20.9451f, 17.0772f, 21.4521f, 18.0447f, 21.3463f, 18.8329f)
                curveTo(21.2538f, 19.5207f, 20.8794f, 20.139f, 20.3131f, 20.54f)
                curveTo(19.664f, 20.9995f, 18.5721f, 20.9999f, 16.3893f, 20.9999f)
                horizontalLineTo(7.61093f)
                curveTo(5.42804f, 20.9999f, 4.33623f, 20.9995f, 3.6871f, 20.54f)
                curveTo(3.1208f, 20.139f, 2.74637f, 19.5207f, 2.6539f, 18.8329f)
                curveTo(2.54806f, 18.0447f, 3.05509f, 17.0772f, 4.06796f, 15.1435f)
                lineTo(8.45663f, 6.76459f)
                curveTo(9.60427f, 4.57365f, 10.1784f, 3.47805f, 10.9459f, 3.12103f)
                close()
                moveTo(12.0006f, 15.8691f)
                curveTo(11.1363f, 15.8692f, 10.4352f, 16.5702f, 10.4352f, 17.4345f)
                curveTo(10.4353f, 18.2988f, 11.1363f, 18.9998f, 12.0006f, 18.9999f)
                curveTo(12.8649f, 18.9998f, 13.5659f, 18.2988f, 13.566f, 17.4345f)
                curveTo(13.5659f, 16.5702f, 12.8649f, 15.8692f, 12.0006f, 15.8691f)
                close()
                moveTo(12.0006f, 6.99994f)
                curveTo(10.6935f, 7.00008f, 9.74928f, 8.25097f, 10.108f, 9.50775f)
                lineTo(11.3355f, 13.8027f)
                curveTo(11.4205f, 14.0994f, 11.6919f, 14.3045f, 12.0006f, 14.3046f)
                curveTo(12.3092f, 14.3045f, 12.5807f, 14.0994f, 12.6656f, 13.8027f)
                lineTo(13.8922f, 9.50775f)
                curveTo(14.251f, 8.25092f, 13.3077f, 7.00007f, 12.0006f, 6.99994f)
                close()
            }
        }.also { _alerttriangle = it }

    /** `alert.svg` */
    val Alert: ImageVector
        get() = _alert ?: icon("Alert") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.9526f, 15.8262f)
                curveTo(13.1052f, 15.8262f, 14.0395f, 16.7605f, 14.0395f, 17.9131f)
                curveTo(14.0395f, 19.0656f, 13.1052f, 20f, 11.9526f, 20f)
                curveTo(10.8002f, 19.9998f, 9.86578f, 19.0655f, 9.86572f, 17.9131f)
                curveTo(9.86572f, 16.7606f, 10.8002f, 15.8264f, 11.9526f, 15.8262f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.9536f, 4f)
                curveTo(13.6965f, 4.00025f, 14.9549f, 5.66882f, 14.4761f, 7.34473f)
                lineTo(12.8403f, 13.0703f)
                curveTo(12.7272f, 13.4661f, 12.3652f, 13.7391f, 11.9536f, 13.7393f)
                curveTo(11.5419f, 13.7393f, 11.1801f, 13.4661f, 11.0669f, 13.0703f)
                lineTo(9.43017f, 7.34473f)
                curveTo(8.9513f, 5.66869f, 10.2105f, 4f, 11.9536f, 4f)
                close()
            }
        }.also { _alert = it }

    /** `apple.svg` */
    val Apple: ImageVector
        get() = _apple ?: icon("Apple", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 10.1882f)
                curveTo(16.9706f, 7.34292f, 21f, 9.2679f, 21f, 13.9822f)
                curveTo(20.9999f, 18.6964f, 16.9999f, 24.4146f, 12f, 20.6209f)
                curveTo(7.00007f, 24.4146f, 3.00011f, 18.6964f, 3f, 13.9822f)
                curveTo(3f, 9.2679f, 7.02944f, 7.34292f, 12f, 10.1882f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.75f, 3.60719f)
                curveTo(13.2782f, 3.60494f, 13.9045f, 3.93361f, 14.4141f, 4.44313f)
                curveTo(14.9236f, 4.95265f, 15.2522f, 5.57901f, 15.25f, 6.10719f)
                curveTo(15.2522f, 6.63987f, 14.9236f, 7.03063f, 14.4141f, 7.27125f)
                curveTo(14.3916f, 7.28198f, 14.3691f, 7.29275f, 14.3467f, 7.30348f)
                curveTo(13.9406f, 7.49741f, 13.534f, 7.69158f, 13.1279f, 7.88551f)
                curveTo(13.1055f, 7.89623f, 13.083f, 7.90701f, 13.0605f, 7.91774f)
                curveTo(12.7903f, 8.04532f, 12.4253f, 8.06171f, 12.0869f, 8.00465f)
                curveTo(11.7463f, 7.94518f, 11.46f, 7.81715f, 11.25f, 7.60719f)
                curveTo(11.04f, 7.39723f, 10.912f, 7.11093f, 10.8525f, 6.77028f)
                curveTo(10.7955f, 6.43193f, 10.8119f, 6.06685f, 10.9395f, 5.79664f)
                curveTo(10.9502f, 5.77419f, 10.961f, 5.75171f, 10.9717f, 5.72926f)
                curveTo(11.1656f, 5.3232f, 11.3598f, 4.91657f, 11.5537f, 4.51051f)
                curveTo(11.5644f, 4.48805f, 11.5752f, 4.46559f, 11.5859f, 4.44313f)
                curveTo(11.8266f, 3.93361f, 12.2173f, 3.60494f, 12.75f, 3.60719f)
                close()
            }
        }.also { _apple = it }

    /** `archive.svg` */
    val Archive: ImageVector
        get() = _archive ?: icon("Archive") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.9346f, 9.07617f)
                curveTo(16.1274f, 8.97649f, 17.7241f, 8.92669f, 18.3164f, 9.44434f)
                curveTo(18.3817f, 9.50143f, 18.4048f, 9.52447f, 18.4639f, 9.58789f)
                curveTo(18.9997f, 10.1637f, 19f, 11.5073f, 19f, 14.1934f)
                curveTo(19f, 16.8343f, 18.9998f, 18.155f, 18.2256f, 19.0117f)
                curveTo(18.1579f, 19.0866f, 18.0866f, 19.1579f, 18.0117f, 19.2256f)
                curveTo(17.155f, 19.9998f, 15.8343f, 20f, 13.1934f, 20f)
                horizontalLineTo(10.8066f)
                curveTo(8.16574f, 20f, 6.84497f, 19.9998f, 5.98828f, 19.2256f)
                curveTo(5.91344f, 19.1579f, 5.84206f, 19.0866f, 5.77441f, 19.0117f)
                curveTo(5.00023f, 18.155f, 5f, 16.8343f, 5f, 14.1934f)
                curveTo(5f, 11.5073f, 5.00025f, 10.1637f, 5.53613f, 9.58789f)
                curveTo(5.59516f, 9.52447f, 5.61826f, 9.50143f, 5.68359f, 9.44434f)
                curveTo(6.27589f, 8.92669f, 7.8726f, 8.97649f, 11.0654f, 9.07617f)
                curveTo(11.3654f, 9.08554f, 11.6769f, 9.09082f, 12f, 9.09082f)
                curveTo(12.3231f, 9.09082f, 12.6346f, 9.08554f, 12.9346f, 9.07617f)
                close()
                moveTo(12f, 12f)
                curveTo(11.2869f, 12f, 10.725f, 12.0166f, 10.3047f, 12.0371f)
                curveTo(9.66842f, 12.0682f, 9f, 12.363f, 9f, 13f)
                curveTo(9f, 13.637f, 9.66842f, 13.9318f, 10.3047f, 13.9629f)
                curveTo(10.725f, 13.9834f, 11.2869f, 14f, 12f, 14f)
                curveTo(12.7131f, 14f, 13.275f, 13.9834f, 13.6953f, 13.9629f)
                curveTo(14.3316f, 13.9318f, 15f, 13.637f, 15f, 13f)
                curveTo(15f, 12.363f, 14.3316f, 12.0682f, 13.6953f, 12.0371f)
                curveTo(13.275f, 12.0166f, 12.7131f, 12f, 12f, 12f)
                close()
                moveTo(18.6494f, 4f)
                curveTo(19.3953f, 4.00014f, 19.9999f, 4.60474f, 20f, 5.35059f)
                curveTo(20f, 6.01305f, 19.5206f, 6.57368f, 18.8623f, 6.64746f)
                curveTo(17.5465f, 6.79493f, 15.1509f, 7f, 12f, 7f)
                curveTo(8.8491f, 7f, 6.4535f, 6.79493f, 5.1377f, 6.64746f)
                curveTo(4.47935f, 6.57368f, 4f, 6.01305f, 4f, 5.35059f)
                curveTo(4.00014f, 4.60474f, 4.60474f, 4.00014f, 5.35059f, 4f)
                horizontalLineTo(18.6494f)
                close()
            }
        }.also { _archive = it }

    /** `arrow-down-box.svg` */
    val ArrowDownBox: ImageVector
        get() = _arrowdownbox ?: icon("ArrowDownBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5277f, 18.5287f, 20.5475f, 15.8058f, 20.8214f)
                curveTo(14.7491f, 20.9277f, 13.4835f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5171f, 21.0001f, 9.25211f, 20.9276f, 8.1955f, 20.8214f)
                curveTo(5.47245f, 20.5476f, 3.45266f, 18.5279f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07265f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.45277f, 5.47156f, 5.47254f, 3.45259f, 8.1955f, 3.17883f)
                curveTo(9.25211f, 3.07262f, 10.5171f, 3.00013f, 12.0002f, 3.00012f)
                curveTo(13.4835f, 3.00012f, 14.7491f, 3.07259f, 15.8058f, 3.17883f)
                curveTo(18.5286f, 3.45273f, 20.5476f, 5.47169f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                close()
                moveTo(16.8781f, 12.8282f)
                curveTo(17.2686f, 12.4377f, 17.2686f, 11.8047f, 16.8781f, 11.4142f)
                curveTo(16.4875f, 11.0242f, 15.8544f, 11.0239f, 15.4641f, 11.4142f)
                lineTo(13.0978f, 13.7814f)
                curveTo(13.1877f, 12.0389f, 13.2765f, 10.2953f, 13.3664f, 8.55286f)
                curveTo(13.3719f, 8.44571f, 13.3775f, 8.33773f, 13.383f, 8.23059f)
                curveTo(13.4013f, 7.87733f, 13.2776f, 7.53707f, 13.0275f, 7.28723f)
                curveTo(12.7778f, 7.0377f, 12.4217f, 6.89661f, 12.05f, 6.89661f)
                curveTo(11.6782f, 6.8968f, 11.322f, 7.03739f, 11.0724f, 7.28723f)
                curveTo(10.8224f, 7.53705f, 10.6988f, 7.87736f, 10.717f, 8.23059f)
                curveTo(10.7225f, 8.33771f, 10.7281f, 8.44574f, 10.7336f, 8.55286f)
                curveTo(10.8203f, 10.2344f, 10.9076f, 11.9171f, 10.9943f, 13.5988f)
                lineTo(8.80878f, 11.4142f)
                curveTo(8.41822f, 11.0241f, 7.78508f, 11.0238f, 7.39471f, 11.4142f)
                curveTo(7.00435f, 11.8045f, 7.00467f, 12.4377f, 7.39471f, 12.8282f)
                lineTo(11.4289f, 16.8634f)
                curveTo(11.8194f, 17.2539f, 12.4534f, 17.2539f, 12.8439f, 16.8634f)
                lineTo(16.8781f, 12.8282f)
                close()
            }
        }.also { _arrowdownbox = it }

    /** `arrow-down.svg` */
    val ArrowDown: ImageVector
        get() = _arrowdown ?: icon("ArrowDown") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.4243f, 13.06f)
                curveTo(20.01f, 12.4742f, 20.01f, 11.5247f, 19.4243f, 10.9389f)
                curveTo(18.8385f, 10.3532f, 17.8889f, 10.3532f, 17.3032f, 10.9389f)
                lineTo(13.4252f, 14.8178f)
                curveTo(13.5632f, 12.0028f, 13.7002f, 9.18744f, 13.8383f, 6.37249f)
                curveTo(13.8466f, 6.20296f, 13.8554f, 6.03323f, 13.8637f, 5.8637f)
                curveTo(13.8901f, 5.33327f, 13.7021f, 4.82374f, 13.3266f, 4.44866f)
                curveTo(12.952f, 4.07383f, 12.4203f, 3.8637f, 11.8637f, 3.8637f)
                curveTo(11.3072f, 3.86375f, 10.7754f, 4.07387f, 10.4008f, 4.44866f)
                curveTo(10.0254f, 4.82371f, 9.83733f, 5.33336f, 9.8637f, 5.8637f)
                curveTo(9.87202f, 6.03324f, 9.88078f, 6.20295f, 9.88909f, 6.37249f)
                curveTo(10.0225f, 9.0921f, 10.1562f, 11.812f, 10.2895f, 14.5317f)
                lineTo(6.69671f, 10.9389f)
                curveTo(6.11099f, 10.3532f, 5.16142f, 10.3533f, 4.57562f, 10.9389f)
                curveTo(3.98983f, 11.5247f, 3.98983f, 12.4742f, 4.57562f, 13.06f)
                lineTo(10.9389f, 19.4242f)
                curveTo(11.5247f, 20.01f, 12.4752f, 20.01f, 13.061f, 19.4242f)
                lineTo(19.4243f, 13.06f)
                close()
            }
        }.also { _arrowdown = it }

    /** `arrow-left-box.svg` */
    val ArrowLeftBox: ImageVector
        get() = _arrowleftbox ?: icon("ArrowLeftBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(10.5171f, 3.00013f, 9.25211f, 3.07262f, 8.1955f, 3.17883f)
                curveTo(5.47257f, 3.45259f, 3.45279f, 5.47159f, 3.17889f, 8.19446f)
                curveTo(3.07265f, 9.25118f, 3.00018f, 10.5168f, 3.00018f, 12.0001f)
                curveTo(3.00019f, 13.4832f, 3.07268f, 14.7482f, 3.17889f, 15.8048f)
                curveTo(3.45266f, 18.5279f, 5.47245f, 20.5476f, 8.1955f, 20.8214f)
                curveTo(9.25211f, 20.9276f, 10.5171f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(13.4835f, 21.0001f, 14.7491f, 20.9277f, 15.8058f, 20.8214f)
                curveTo(18.5287f, 20.5475f, 20.5477f, 18.5278f, 20.8215f, 15.8048f)
                curveTo(20.9277f, 14.7482f, 21.0002f, 13.4832f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 10.5168f, 20.9277f, 9.25118f, 20.8215f, 8.19446f)
                curveTo(20.5476f, 5.47171f, 18.5286f, 3.4527f, 15.8058f, 3.17883f)
                curveTo(14.7491f, 3.07259f, 13.4835f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(11.1721f, 7.12219f)
                curveTo(11.5626f, 6.73168f, 12.1956f, 6.73167f, 12.5861f, 7.12219f)
                curveTo(12.9761f, 7.51276f, 12.9764f, 8.14592f, 12.5861f, 8.53625f)
                lineTo(10.2189f, 10.9025f)
                curveTo(11.9614f, 10.8126f, 13.705f, 10.7238f, 15.4474f, 10.6339f)
                curveTo(15.5546f, 10.6284f, 15.6626f, 10.6228f, 15.7697f, 10.6173f)
                curveTo(16.123f, 10.5991f, 16.4632f, 10.7227f, 16.7131f, 10.9728f)
                curveTo(16.9626f, 11.2225f, 17.1037f, 11.5786f, 17.1037f, 11.9503f)
                curveTo(17.1035f, 12.3221f, 16.9629f, 12.6783f, 16.7131f, 12.9279f)
                curveTo(16.4633f, 13.1779f, 16.1229f, 13.3016f, 15.7697f, 13.2833f)
                curveTo(15.6626f, 13.2778f, 15.5546f, 13.2722f, 15.4474f, 13.2667f)
                curveTo(13.7659f, 13.18f, 12.0832f, 13.0927f, 10.4016f, 13.006f)
                lineTo(12.5861f, 15.1915f)
                curveTo(12.9762f, 15.5821f, 12.9765f, 16.2152f, 12.5861f, 16.6056f)
                curveTo(12.1958f, 16.996f, 11.5626f, 16.9956f, 11.1721f, 16.6056f)
                lineTo(7.1369f, 12.5714f)
                curveTo(6.74638f, 12.1809f, 6.74638f, 11.5469f, 7.1369f, 11.1564f)
                lineTo(11.1721f, 7.12219f)
                close()
            }
        }.also { _arrowleftbox = it }

    /** `arrow-left-down-box.svg` */
    val ArrowLeftDownBox: ImageVector
        get() = _arrowleftdownbox ?: icon("ArrowLeftDownBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(5.63619f, 5.63667f)
                curveTo(4.58748f, 6.68539f, 3.74427f, 7.63111f, 3.07224f, 8.45336f)
                curveTo(1.34041f, 10.5723f, 1.33986f, 13.4282f, 3.07154f, 15.5472f)
                curveTo(3.74364f, 16.3696f, 4.58732f, 17.3157f, 5.63619f, 18.3646f)
                curveTo(6.68489f, 19.4133f, 7.63063f, 20.2565f, 8.45288f, 20.9285f)
                curveTo(10.5719f, 22.6604f, 13.4284f, 22.6604f, 15.5474f, 20.9285f)
                curveTo(16.3697f, 20.2565f, 17.3154f, 19.4133f, 18.3641f, 18.3646f)
                curveTo(19.413f, 17.3157f, 20.2567f, 16.3696f, 20.9288f, 15.5472f)
                curveTo(22.6605f, 13.4282f, 22.6599f, 10.5723f, 20.9281f, 8.45336f)
                curveTo(20.256f, 7.63111f, 19.4128f, 6.68539f, 18.3641f, 5.63667f)
                curveTo(17.3152f, 4.5878f, 16.3691f, 3.74412f, 15.5467f, 3.07203f)
                curveTo(13.4278f, 1.34043f, 10.5725f, 1.3404f, 8.45357f, 3.07203f)
                curveTo(7.63123f, 3.74412f, 6.68506f, 4.5878f, 5.63619f, 5.63667f)
                close()
                moveTo(7.96536f, 9.13699f)
                curveTo(7.96537f, 8.58471f, 8.41297f, 8.13709f, 8.96525f, 8.13709f)
                curveTo(9.51717f, 8.13753f, 9.96514f, 8.58497f, 9.96515f, 9.13699f)
                lineTo(9.96445f, 12.484f)
                curveTo(11.133f, 11.1884f, 12.3032f, 9.89263f, 13.4717f, 8.59699f)
                curveTo(13.5435f, 8.51732f, 13.616f, 8.43704f, 13.6878f, 8.35737f)
                curveTo(13.9247f, 8.09467f, 14.2527f, 7.94151f, 14.6062f, 7.94167f)
                curveTo(14.9592f, 7.94179f, 15.3108f, 8.09385f, 15.5737f, 8.35668f)
                curveTo(15.8364f, 8.61973f, 15.9889f, 8.97099f, 15.9887f, 9.32412f)
                curveTo(15.9888f, 9.67758f, 15.8356f, 10.0057f, 15.573f, 10.2425f)
                curveTo(15.4933f, 10.3144f, 15.413f, 10.3868f, 15.3334f, 10.4587f)
                curveTo(14.083f, 11.5864f, 12.8314f, 12.7145f, 11.581f, 13.8423f)
                lineTo(14.6711f, 13.843f)
                curveTo(15.2231f, 13.8433f, 15.671f, 14.2908f, 15.671f, 14.8429f)
                curveTo(15.671f, 15.3949f, 15.2231f, 15.8424f, 14.6711f, 15.8428f)
                lineTo(8.96525f, 15.8435f)
                curveTo(8.41297f, 15.8435f, 7.96467f, 15.3952f, 7.96467f, 14.8429f)
                lineTo(7.96536f, 9.13699f)
                close()
            }
        }.also { _arrowleftdownbox = it }

    /** `arrow-left-down.svg` */
    val ArrowLeftDown: ImageVector
        get() = _arrowleftdown ?: icon("ArrowLeftDown") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.50012f, 8.99988f)
                curveTo(4.50012f, 8.17145f, 5.17169f, 7.49988f, 6.00012f, 7.49988f)
                curveTo(6.82855f, 7.49988f, 7.50012f, 8.17145f, 7.50012f, 8.99988f)
                verticalLineTo(14.3788f)
                lineTo(16.9396f, 4.93933f)
                curveTo(17.5254f, 4.35354f, 18.4749f, 4.35354f, 19.0607f, 4.93933f)
                curveTo(19.6465f, 5.52512f, 19.6465f, 6.47464f, 19.0607f, 7.06042f)
                lineTo(9.62122f, 16.4999f)
                horizontalLineTo(15.0001f)
                curveTo(15.8285f, 16.4999f, 16.5001f, 17.1715f, 16.5001f, 17.9999f)
                curveTo(16.5001f, 18.8283f, 15.8285f, 19.4999f, 15.0001f, 19.4999f)
                horizontalLineTo(6.00012f)
                curveTo(5.17169f, 19.4999f, 4.50012f, 18.8283f, 4.50012f, 17.9999f)
                verticalLineTo(8.99988f)
                close()
            }
        }.also { _arrowleftdown = it }

    /** `arrow-left-up-box.svg` */
    val ArrowLeftUpBox: ImageVector
        get() = _arrowleftupbox ?: icon("ArrowLeftUpBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(5.63622f, 18.3641f)
                curveTo(4.58751f, 17.3154f, 3.7443f, 16.3697f, 3.07227f, 15.5474f)
                curveTo(1.34044f, 13.4285f, 1.33989f, 10.5726f, 3.07158f, 8.45357f)
                curveTo(3.74367f, 7.63124f, 4.58735f, 6.68506f, 5.63622f, 5.63619f)
                curveTo(6.68492f, 4.5875f, 7.63066f, 3.74427f, 8.45291f, 3.07224f)
                curveTo(10.572f, 1.34034f, 13.4284f, 1.34034f, 15.5475f, 3.07224f)
                curveTo(16.3697f, 3.74427f, 17.3154f, 4.58749f, 18.3641f, 5.63619f)
                curveTo(19.413f, 6.68506f, 20.2567f, 7.63124f, 20.9288f, 8.45357f)
                curveTo(22.6605f, 10.5726f, 22.6599f, 13.4284f, 20.9281f, 15.5474f)
                curveTo(20.2561f, 16.3697f, 19.4129f, 17.3154f, 18.3641f, 18.3641f)
                curveTo(17.3153f, 19.413f, 16.3691f, 20.2567f, 15.5468f, 20.9288f)
                curveTo(13.4278f, 22.6604f, 10.5725f, 22.6604f, 8.4536f, 20.9288f)
                curveTo(7.63126f, 20.2567f, 6.68509f, 19.413f, 5.63622f, 18.3641f)
                close()
                moveTo(7.96539f, 14.8638f)
                curveTo(7.9654f, 15.4161f, 8.413f, 15.8637f, 8.96528f, 15.8637f)
                curveTo(9.5172f, 15.8633f, 9.96517f, 15.4158f, 9.96518f, 14.8638f)
                lineTo(9.96449f, 11.5168f)
                curveTo(11.1331f, 12.8124f, 12.3032f, 14.1082f, 13.4717f, 15.4038f)
                curveTo(13.5436f, 15.4835f, 13.616f, 15.5637f, 13.6878f, 15.6434f)
                curveTo(13.9247f, 15.9061f, 14.2528f, 16.0593f, 14.6063f, 16.0591f)
                curveTo(14.9593f, 16.059f, 15.3109f, 15.9069f, 15.5737f, 15.6441f)
                curveTo(15.8365f, 15.3811f, 15.9889f, 15.0298f, 15.9887f, 14.6767f)
                curveTo(15.9889f, 14.3232f, 15.8357f, 13.9951f, 15.573f, 13.7583f)
                curveTo(15.4934f, 13.6864f, 15.413f, 13.614f, 15.3334f, 13.5421f)
                curveTo(14.083f, 12.4144f, 12.8314f, 11.2863f, 11.581f, 10.1585f)
                lineTo(14.6712f, 10.1578f)
                curveTo(15.2231f, 10.1574f, 15.671f, 9.70997f, 15.6711f, 9.15792f)
                curveTo(15.6711f, 8.60586f, 15.2231f, 8.15839f, 14.6712f, 8.15802f)
                lineTo(8.96528f, 8.15733f)
                curveTo(8.413f, 8.15733f, 7.9647f, 8.60563f, 7.9647f, 9.15792f)
                lineTo(7.96539f, 14.8638f)
                close()
            }
        }.also { _arrowleftupbox = it }

    /** `arrow-left-up.svg` */
    val ArrowLeftUp: ImageVector
        get() = _arrowleftup ?: icon("ArrowLeftUp") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.50012f, 15f)
                curveTo(4.50012f, 15.8284f, 5.17169f, 16.5f, 6.00012f, 16.5f)
                curveTo(6.82855f, 16.5f, 7.50012f, 15.8284f, 7.50012f, 15f)
                verticalLineTo(9.62109f)
                lineTo(16.9396f, 19.0605f)
                curveTo(17.5254f, 19.6463f, 18.4749f, 19.6463f, 19.0607f, 19.0605f)
                curveTo(19.6465f, 18.4748f, 19.6465f, 17.5252f, 19.0607f, 16.9395f)
                lineTo(9.62122f, 7.5f)
                horizontalLineTo(15.0001f)
                curveTo(15.8285f, 7.5f, 16.5001f, 6.82843f, 16.5001f, 6f)
                curveTo(16.5001f, 5.17157f, 15.8285f, 4.5f, 15.0001f, 4.5f)
                horizontalLineTo(6.00012f)
                curveTo(5.17169f, 4.5f, 4.50012f, 5.17157f, 4.50012f, 6f)
                verticalLineTo(15f)
                close()
            }
        }.also { _arrowleftup = it }

    /** `arrow-left.svg` */
    val ArrowLeft: ImageVector
        get() = _arrowleft ?: icon("ArrowLeft") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.8036f, 4.43934f)
                curveTo(11.3894f, 3.85356f, 12.3389f, 3.85355f, 12.9247f, 4.43934f)
                curveTo(13.5104f, 5.02513f, 13.5104f, 5.97468f, 12.9247f, 6.56043f)
                lineTo(9.04578f, 10.4384f)
                curveTo(11.8608f, 10.3004f, 14.6762f, 10.1634f, 17.4911f, 10.0253f)
                curveTo(17.6606f, 10.017f, 17.8304f, 10.0082f, 17.9999f, 9.99988f)
                curveTo(18.5303f, 9.9735f, 19.0398f, 10.1615f, 19.4149f, 10.537f)
                curveTo(19.7898f, 10.9116f, 19.9999f, 11.4433f, 19.9999f, 11.9999f)
                curveTo(19.9998f, 12.5564f, 19.7897f, 13.0882f, 19.4149f, 13.4628f)
                curveTo(19.0399f, 13.8382f, 18.5302f, 14.0263f, 17.9999f, 13.9999f)
                curveTo(17.8303f, 13.9916f, 17.6606f, 13.9828f, 17.4911f, 13.9745f)
                curveTo(14.7715f, 13.8411f, 12.0516f, 13.7074f, 9.33192f, 13.5741f)
                lineTo(12.9247f, 17.1669f)
                curveTo(13.5104f, 17.7526f, 13.5103f, 18.7022f, 12.9247f, 19.288f)
                curveTo(12.3389f, 19.8738f, 11.3894f, 19.8738f, 10.8036f, 19.288f)
                lineTo(4.43934f, 12.9247f)
                curveTo(3.85355f, 12.3389f, 3.85355f, 11.3884f, 4.43934f, 10.8026f)
                lineTo(10.8036f, 4.43934f)
                close()
            }
        }.also { _arrowleft = it }

    /** `arrow-right-box.svg` */
    val ArrowRightBox: ImageVector
        get() = _arrowrightbox ?: icon("ArrowRightBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5279f, 18.5279f, 20.5476f, 15.8049f, 20.8214f)
                curveTo(14.7483f, 20.9276f, 13.4833f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(12.8283f, 7.12219f)
                curveTo(12.4378f, 6.73168f, 11.8048f, 6.73167f, 11.4142f, 7.12219f)
                curveTo(11.0243f, 7.51276f, 11.0239f, 8.14592f, 11.4142f, 8.53625f)
                lineTo(13.7814f, 10.9025f)
                curveTo(12.039f, 10.8126f, 10.2953f, 10.7238f, 8.55292f, 10.6339f)
                curveTo(8.44577f, 10.6284f, 8.33779f, 10.6228f, 8.23065f, 10.6173f)
                curveTo(7.87739f, 10.5991f, 7.53713f, 10.7227f, 7.28729f, 10.9728f)
                curveTo(7.03776f, 11.2225f, 6.89667f, 11.5786f, 6.89667f, 11.9503f)
                curveTo(6.89686f, 12.3221f, 7.03745f, 12.6783f, 7.28729f, 12.9279f)
                curveTo(7.53711f, 13.1779f, 7.87742f, 13.3016f, 8.23065f, 13.2833f)
                curveTo(8.33777f, 13.2778f, 8.4458f, 13.2722f, 8.55292f, 13.2667f)
                curveTo(10.2345f, 13.18f, 11.9172f, 13.0927f, 13.5988f, 13.006f)
                lineTo(11.4142f, 15.1915f)
                curveTo(11.0242f, 15.5821f, 11.0239f, 16.2152f, 11.4142f, 16.6056f)
                curveTo(11.8046f, 16.996f, 12.4377f, 16.9956f, 12.8283f, 16.6056f)
                lineTo(16.8635f, 12.5714f)
                curveTo(17.254f, 12.1809f, 17.254f, 11.5469f, 16.8635f, 11.1564f)
                lineTo(12.8283f, 7.12219f)
                close()
            }
        }.also { _arrowrightbox = it }

    /** `arrow-right-down-box.svg` */
    val ArrowRightDownBox: ImageVector
        get() = _arrowrightdownbox ?: icon("ArrowRightDownBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(18.3641f, 5.63662f)
                curveTo(19.4128f, 6.68533f, 20.256f, 7.63106f, 20.9281f, 8.4533f)
                curveTo(22.6599f, 10.5723f, 22.6605f, 13.4281f, 20.9288f, 15.5472f)
                curveTo(20.2567f, 16.3695f, 19.413f, 17.3157f, 18.3641f, 18.3645f)
                curveTo(17.3154f, 19.4132f, 16.3697f, 20.2565f, 15.5474f, 20.9285f)
                curveTo(13.4284f, 22.6604f, 10.572f, 22.6604f, 8.4529f, 20.9285f)
                curveTo(7.63065f, 20.2565f, 6.68492f, 19.4132f, 5.63621f, 18.3645f)
                curveTo(4.58734f, 17.3157f, 3.74366f, 16.3695f, 3.07156f, 15.5472f)
                curveTo(1.33984f, 13.4281f, 1.34041f, 10.5723f, 3.07225f, 8.4533f)
                curveTo(3.74429f, 7.63106f, 4.5875f, 6.68533f, 5.63621f, 5.63662f)
                curveTo(6.68508f, 4.58775f, 7.63125f, 3.74406f, 8.45359f, 3.07197f)
                curveTo(10.5725f, 1.34037f, 13.4278f, 1.34034f, 15.5468f, 3.07197f)
                curveTo(16.3691f, 3.74406f, 17.3153f, 4.58775f, 18.3641f, 5.63662f)
                close()
                moveTo(16.035f, 9.13693f)
                curveTo(16.035f, 8.58465f, 15.5873f, 8.13704f, 15.0351f, 8.13704f)
                curveTo(14.4832f, 8.13747f, 14.0352f, 8.58492f, 14.0352f, 9.13693f)
                lineTo(14.0359f, 12.484f)
                curveTo(12.8673f, 11.1883f, 11.6972f, 9.89257f, 10.5286f, 8.59694f)
                curveTo(10.4568f, 8.51726f, 10.3844f, 8.43699f, 10.3125f, 8.35732f)
                curveTo(10.0756f, 8.09462f, 9.74759f, 7.94145f, 9.39409f, 7.94162f)
                curveTo(9.04109f, 7.94173f, 8.68949f, 8.0938f, 8.42665f, 8.35663f)
                curveTo(8.16389f, 8.61967f, 8.01145f, 8.97094f, 8.01164f, 9.32407f)
                curveTo(8.01148f, 9.67753f, 8.16469f, 10.0056f, 8.42735f, 10.2425f)
                curveTo(8.50699f, 10.3143f, 8.58731f, 10.3868f, 8.66696f, 10.4586f)
                curveTo(9.91732f, 11.5863f, 11.1689f, 12.7144f, 12.4193f, 13.8422f)
                lineTo(9.32918f, 13.8429f)
                curveTo(8.77722f, 13.8433f, 8.3293f, 14.2908f, 8.32929f, 14.8428f)
                curveTo(8.32929f, 15.3949f, 8.77721f, 15.8423f, 9.32918f, 15.8427f)
                lineTo(15.0351f, 15.8434f)
                curveTo(15.5873f, 15.8434f, 16.0356f, 15.3951f, 16.0356f, 14.8428f)
                lineTo(16.035f, 9.13693f)
                close()
            }
        }.also { _arrowrightdownbox = it }

    /** `arrow-right-down.svg` */
    val ArrowRightDown: ImageVector
        get() = _arrowrightdown ?: icon("ArrowRightDown") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.5f, 8.99989f)
                curveTo(19.5f, 8.17146f, 18.8284f, 7.49989f, 18f, 7.49989f)
                curveTo(17.1716f, 7.49989f, 16.5f, 8.17146f, 16.5f, 8.99989f)
                verticalLineTo(14.3788f)
                lineTo(7.06056f, 4.93934f)
                curveTo(6.47477f, 4.35355f, 5.52525f, 4.35355f, 4.93946f, 4.93934f)
                curveTo(4.35368f, 5.52513f, 4.35368f, 6.47465f, 4.93946f, 7.06043f)
                lineTo(14.3789f, 16.4999f)
                horizontalLineTo(9.00001f)
                curveTo(8.17158f, 16.4999f, 7.50001f, 17.1715f, 7.50001f, 17.9999f)
                curveTo(7.50001f, 18.8283f, 8.17158f, 19.4999f, 9.00001f, 19.4999f)
                horizontalLineTo(18f)
                curveTo(18.8284f, 19.4999f, 19.5f, 18.8283f, 19.5f, 17.9999f)
                verticalLineTo(8.99989f)
                close()
            }
        }.also { _arrowrightdown = it }

    /** `arrow-right-up-box.svg` */
    val ArrowRightUpBox: ImageVector
        get() = _arrowrightupbox ?: icon("ArrowRightUpBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(18.3642f, 18.3641f)
                curveTo(19.4129f, 17.3153f, 20.2561f, 16.3696f, 20.9281f, 15.5474f)
                curveTo(22.6599f, 13.4284f, 22.6605f, 10.5725f, 20.9288f, 8.45351f)
                curveTo(20.2567f, 7.63118f, 19.413f, 6.685f, 18.3642f, 5.63613f)
                curveTo(17.3155f, 4.58744f, 16.3697f, 3.74421f, 15.5475f, 3.07218f)
                curveTo(13.4284f, 1.34028f, 10.572f, 1.34028f, 8.45293f, 3.07218f)
                curveTo(7.63068f, 3.74421f, 6.68495f, 4.58743f, 5.63624f, 5.63613f)
                curveTo(4.58737f, 6.685f, 3.74369f, 7.63118f, 3.07159f, 8.45351f)
                curveTo(1.33987f, 10.5726f, 1.34044f, 13.4284f, 3.07229f, 15.5474f)
                curveTo(3.74432f, 16.3696f, 4.58753f, 17.3153f, 5.63624f, 18.3641f)
                curveTo(6.68511f, 19.4129f, 7.63128f, 20.2566f, 8.45362f, 20.9287f)
                curveTo(10.5726f, 22.6603f, 13.4278f, 22.6603f, 15.5468f, 20.9287f)
                curveTo(16.3691f, 20.2566f, 17.3153f, 19.4129f, 18.3642f, 18.3641f)
                close()
                moveTo(16.035f, 14.8637f)
                curveTo(16.035f, 15.416f, 15.5874f, 15.8636f, 15.0351f, 15.8636f)
                curveTo(14.4832f, 15.8632f, 14.0352f, 15.4158f, 14.0352f, 14.8637f)
                lineTo(14.0359f, 11.5167f)
                curveTo(12.8673f, 12.8124f, 11.6972f, 14.1081f, 10.5287f, 15.4037f)
                curveTo(10.4568f, 15.4834f, 10.3844f, 15.5637f, 10.3125f, 15.6434f)
                curveTo(10.0756f, 15.9061f, 9.74762f, 16.0592f, 9.39412f, 16.0591f)
                curveTo(9.04112f, 16.0589f, 8.68952f, 15.9069f, 8.42669f, 15.644f)
                curveTo(8.16392f, 15.381f, 8.01148f, 15.0297f, 8.01167f, 14.6766f)
                curveTo(8.01151f, 14.3231f, 8.16472f, 13.9951f, 8.42738f, 13.7582f)
                curveTo(8.50703f, 13.6864f, 8.58734f, 13.6139f, 8.66699f, 13.5421f)
                curveTo(9.91735f, 12.4143f, 11.169f, 11.2862f, 12.4194f, 10.1584f)
                lineTo(9.32921f, 10.1578f)
                curveTo(8.77725f, 10.1574f, 8.32933f, 9.70991f, 8.32932f, 9.15786f)
                curveTo(8.32932f, 8.6058f, 8.77724f, 8.15833f, 9.32921f, 8.15796f)
                lineTo(15.0351f, 8.15727f)
                curveTo(15.5874f, 8.15727f, 16.0357f, 8.60557f, 16.0357f, 9.15786f)
                lineTo(16.035f, 14.8637f)
                close()
            }
        }.also { _arrowrightupbox = it }

    /** `arrow-right-up.svg` */
    val ArrowRightUp: ImageVector
        get() = _arrowrightup ?: icon("ArrowRightUp") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.5f, 15f)
                curveTo(19.5f, 15.8284f, 18.8284f, 16.5f, 18f, 16.5f)
                curveTo(17.1716f, 16.5f, 16.5f, 15.8284f, 16.5f, 15f)
                verticalLineTo(9.62109f)
                lineTo(7.06056f, 19.0605f)
                curveTo(6.47477f, 19.6463f, 5.52525f, 19.6463f, 4.93946f, 19.0605f)
                curveTo(4.35368f, 18.4748f, 4.35368f, 17.5252f, 4.93946f, 16.9395f)
                lineTo(14.3789f, 7.5f)
                horizontalLineTo(9.00001f)
                curveTo(8.17158f, 7.5f, 7.50001f, 6.82843f, 7.50001f, 6f)
                curveTo(7.50001f, 5.17157f, 8.17158f, 4.5f, 9.00001f, 4.5f)
                horizontalLineTo(18f)
                curveTo(18.8284f, 4.5f, 19.5f, 5.17157f, 19.5f, 6f)
                verticalLineTo(15f)
                close()
            }
        }.also { _arrowrightup = it }

    /** `arrow-right.svg` */
    val ArrowRight: ImageVector
        get() = _arrowright ?: icon("ArrowRight") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.1963f, 4.43934f)
                curveTo(12.6105f, 3.85356f, 11.661f, 3.85355f, 11.0752f, 4.43934f)
                curveTo(10.4895f, 5.02513f, 10.4894f, 5.97468f, 11.0752f, 6.56043f)
                lineTo(14.9541f, 10.4384f)
                curveTo(12.1391f, 10.3004f, 9.32373f, 10.1634f, 6.50878f, 10.0253f)
                curveTo(6.33925f, 10.017f, 6.16952f, 10.0082f, 5.99999f, 9.99988f)
                curveTo(5.46956f, 9.9735f, 4.96003f, 10.1615f, 4.58495f, 10.537f)
                curveTo(4.21012f, 10.9116f, 4f, 11.4433f, 3.99999f, 11.9999f)
                curveTo(4.00004f, 12.5564f, 4.21016f, 13.0882f, 4.58495f, 13.4628f)
                curveTo(4.96f, 13.8382f, 5.46965f, 14.0263f, 5.99999f, 13.9999f)
                curveTo(6.16953f, 13.9916f, 6.33924f, 13.9828f, 6.50878f, 13.9745f)
                curveTo(9.22839f, 13.8411f, 11.9483f, 13.7074f, 14.668f, 13.5741f)
                lineTo(11.0752f, 17.1669f)
                curveTo(10.4895f, 17.7526f, 10.4896f, 18.7022f, 11.0752f, 19.288f)
                curveTo(11.661f, 19.8738f, 12.6105f, 19.8738f, 13.1963f, 19.288f)
                lineTo(19.5605f, 12.9247f)
                curveTo(20.1463f, 12.3389f, 20.1463f, 11.3884f, 19.5605f, 10.8026f)
                lineTo(13.1963f, 4.43934f)
                close()
            }
        }.also { _arrowright = it }

    /** `arrow-up-box.svg` */
    val ArrowUpBox: ImageVector
        get() = _arrowupbox ?: icon("ArrowUpBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(21.0002f, 12.0001f)
                curveTo(21.0002f, 10.517f, 20.9277f, 9.25205f, 20.8215f, 8.19544f)
                curveTo(20.5477f, 5.47251f, 18.5287f, 3.45273f, 15.8058f, 3.17883f)
                curveTo(14.7491f, 3.07259f, 13.4835f, 3.00012f, 12.0002f, 3.00012f)
                curveTo(10.5171f, 3.00013f, 9.25211f, 3.07262f, 8.1955f, 3.17883f)
                curveTo(5.47245f, 3.4526f, 3.45266f, 5.47239f, 3.17889f, 8.19543f)
                curveTo(3.07268f, 9.25204f, 3.00019f, 10.517f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 13.4834f, 3.07265f, 14.7491f, 3.17889f, 15.8058f)
                curveTo(3.45277f, 18.5287f, 5.47254f, 20.5477f, 8.1955f, 20.8214f)
                curveTo(9.25211f, 20.9276f, 10.5171f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(13.4835f, 21.0001f, 14.7491f, 20.9276f, 15.8058f, 20.8214f)
                curveTo(18.5286f, 20.5475f, 20.5476f, 18.5286f, 20.8215f, 15.8058f)
                curveTo(20.9277f, 14.7491f, 21.0002f, 13.4834f, 21.0002f, 12.0001f)
                close()
                moveTo(16.8781f, 11.172f)
                curveTo(17.2686f, 11.5625f, 17.2686f, 12.1955f, 16.8781f, 12.5861f)
                curveTo(16.4875f, 12.976f, 15.8544f, 12.9764f, 15.4641f, 12.5861f)
                lineTo(13.0978f, 10.2189f)
                curveTo(13.1877f, 11.9614f, 13.2765f, 13.705f, 13.3664f, 15.4474f)
                curveTo(13.3719f, 15.5545f, 13.3775f, 15.6625f, 13.383f, 15.7697f)
                curveTo(13.4013f, 16.1229f, 13.2776f, 16.4632f, 13.0275f, 16.713f)
                curveTo(12.7778f, 16.9625f, 12.4217f, 17.1036f, 12.05f, 17.1036f)
                curveTo(11.6782f, 17.1034f, 11.322f, 16.9629f, 11.0724f, 16.713f)
                curveTo(10.8224f, 16.4632f, 10.6988f, 16.1229f, 10.717f, 15.7697f)
                curveTo(10.7225f, 15.6625f, 10.7281f, 15.5545f, 10.7336f, 15.4474f)
                curveTo(10.8203f, 13.7658f, 10.9076f, 12.0831f, 10.9943f, 10.4015f)
                lineTo(8.80878f, 12.5861f)
                curveTo(8.41822f, 12.9761f, 7.78508f, 12.9764f, 7.39471f, 12.5861f)
                curveTo(7.00435f, 12.1957f, 7.00467f, 11.5626f, 7.39471f, 11.172f)
                lineTo(11.4289f, 7.13684f)
                curveTo(11.8194f, 6.74632f, 12.4534f, 6.74632f, 12.8439f, 7.13684f)
                lineTo(16.8781f, 11.172f)
                close()
            }
        }.also { _arrowupbox = it }

    /** `arrow-up.svg` */
    val ArrowUp: ImageVector
        get() = _arrowup ?: icon("ArrowUp") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.4243f, 10.6673f)
                curveTo(20.01f, 11.2531f, 20.01f, 12.2026f, 19.4243f, 12.7884f)
                curveTo(18.8385f, 13.3741f, 17.8889f, 13.3741f, 17.3032f, 12.7884f)
                lineTo(13.4252f, 8.90949f)
                curveTo(13.5632f, 11.7245f, 13.7002f, 14.5399f, 13.8383f, 17.3548f)
                curveTo(13.8466f, 17.5243f, 13.8554f, 17.6941f, 13.8637f, 17.8636f)
                curveTo(13.8901f, 18.394f, 13.7021f, 18.9036f, 13.3266f, 19.2786f)
                curveTo(12.952f, 19.6535f, 12.4203f, 19.8636f, 11.8637f, 19.8636f)
                curveTo(11.3072f, 19.8635f, 10.7754f, 19.6534f, 10.4008f, 19.2786f)
                curveTo(10.0254f, 18.9036f, 9.83733f, 18.3939f, 9.8637f, 17.8636f)
                curveTo(9.87202f, 17.6941f, 9.88078f, 17.5243f, 9.88909f, 17.3548f)
                curveTo(10.0225f, 14.6352f, 10.1562f, 11.9153f, 10.2895f, 9.19563f)
                lineTo(6.69671f, 12.7884f)
                curveTo(6.11099f, 13.3741f, 5.16142f, 13.374f, 4.57562f, 12.7884f)
                curveTo(3.98983f, 12.2026f, 3.98983f, 11.2531f, 4.57562f, 10.6673f)
                lineTo(10.9389f, 4.30305f)
                curveTo(11.5247f, 3.71726f, 12.4752f, 3.71726f, 13.061f, 4.30305f)
                lineTo(19.4243f, 10.6673f)
                close()
            }
        }.also { _arrowup = it }

    /** `bag.svg` */
    val Bag: ImageVector
        get() = _bag ?: icon("Bag") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.7837f, 4f)
                curveTo(14.3788f, 4f, 15.1771f, 4.00011f, 15.772f, 4.27246f)
                curveTo(16.565f, 4.63574f, 17.1607f, 5.32635f, 17.4038f, 6.16406f)
                curveTo(17.5861f, 6.7924f, 17.4686f, 7.58134f, 17.2349f, 9.15918f)
                curveTo(17.2338f, 9.16608f, 17.232f, 9.17283f, 17.231f, 9.17969f)
                curveTo(17.7426f, 9.28895f, 18.1364f, 9.46471f, 18.4575f, 9.74707f)
                curveTo(18.6745f, 9.93787f, 18.8624f, 10.1597f, 19.0161f, 10.4043f)
                curveTo(19.6178f, 11.3622f, 19.4019f, 12.701f, 18.9692f, 15.3779f)
                curveTo(18.6464f, 17.3755f, 18.4848f, 18.3745f, 17.8677f, 19.04f)
                curveTo(17.7076f, 19.2126f, 17.5274f, 19.3666f, 17.3315f, 19.4971f)
                curveTo(16.576f, 20.0004f, 15.5636f, 20f, 13.5395f, 20f)
                horizontalLineTo(10.4604f)
                curveTo(8.43654f, 20f, 7.42396f, 20.0003f, 6.66845f, 19.4971f)
                curveTo(6.47258f, 19.3666f, 6.2924f, 19.2126f, 6.13232f, 19.04f)
                curveTo(5.51511f, 18.3745f, 5.35361f, 17.3756f, 5.03076f, 15.3779f)
                curveTo(4.59811f, 12.7009f, 4.38207f, 11.3622f, 4.98388f, 10.4043f)
                curveTo(5.13763f, 10.1596f, 5.32548f, 9.93789f, 5.54248f, 9.74707f)
                curveTo(5.8632f, 9.46506f, 6.25636f, 9.28995f, 6.76709f, 9.18066f)
                curveTo(6.76603f, 9.17355f, 6.76522f, 9.16634f, 6.76416f, 9.15918f)
                curveTo(6.53043f, 7.58152f, 6.41299f, 6.79237f, 6.59521f, 6.16406f)
                curveTo(6.83828f, 5.3263f, 7.43495f, 4.63574f, 8.22802f, 4.27246f)
                curveTo(8.82282f, 4.00016f, 9.62054f, 4f, 11.2153f, 4f)
                horizontalLineTo(12.7837f)
                close()
                moveTo(10.269f, 6f)
                curveTo(9.21137f, 6f, 8.68189f, 5.99996f, 8.3833f, 6.33887f)
                curveTo(8.08493f, 6.6778f, 8.15144f, 7.20284f, 8.28466f, 8.25195f)
                lineTo(8.38232f, 9.02148f)
                curveTo(8.97039f, 9.00197f, 9.65585f, 9f, 10.4604f, 9f)
                horizontalLineTo(13.5395f)
                curveTo(14.3429f, 9f, 15.0273f, 9.00206f, 15.6147f, 9.02148f)
                lineTo(15.7134f, 8.25195f)
                curveTo(15.8466f, 7.20259f, 15.9124f, 6.67779f, 15.6138f, 6.33887f)
                curveTo(15.3151f, 6.00033f, 14.7864f, 6f, 13.729f, 6f)
                horizontalLineTo(10.269f)
                close()
            }
        }.also { _bag = it }

    /** `bell-off.svg` */
    val BellOff: ImageVector
        get() = _belloff ?: icon("BellOff") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.365f, 4.604f)
                curveTo(12.561f, 8f, 15.758f, 11.396f, 18.954f, 14.792f)
                curveTo(19.927f, 13.698f, 19.177f, 12.998f, 18.435f, 12.096f)
                curveTo(17.999f, 11.565f, 17.596f, 10.987f, 17.361f, 10.336f)
                curveTo(16.901f, 9.066f, 17.041f, 7.648f, 16.395f, 6.425f)
                curveTo(15.063f, 3.903f, 11.751f, 3.274f, 9.365f, 4.604f)
                close()
                moveTo(18.313f, 20.667f)
                curveTo(19.411f, 21.675f, 21.088f, 20.261f, 20.379f, 18.992f)
                curveTo(20.069f, 18.437f, 19.467f, 17.967f, 19.034f, 17.506f)
                curveTo(17.898f, 16.299f, 16.761f, 15.091f, 15.624f, 13.884f)
                curveTo(13.408f, 11.529f, 11.192f, 9.174f, 8.976f, 6.819f)
                curveTo(7.898f, 5.674f, 6.852f, 4.485f, 5.736f, 3.377f)
                curveTo(4.664f, 2.313f, 2.888f, 3.696f, 3.621f, 5.008f)
                curveTo(3.967f, 5.626f, 4.648f, 6.157f, 5.132f, 6.67f)
                curveTo(6.265f, 7.874f, 7.398f, 9.078f, 8.531f, 10.282f)
                curveTo(10.74f, 12.63f, 12.949f, 14.977f, 15.158f, 17.325f)
                curveTo(16.199f, 18.431f, 17.193f, 19.641f, 18.313f, 20.667f)
                close()
                moveTo(11.062f, 15.6f)
                curveTo(9.533f, 13.975f, 8.004f, 12.35f, 6.474f, 10.725f)
                curveTo(6.055f, 11.551f, 4.771f, 12.796f, 4.619f, 13.434f)
                curveTo(4.526f, 13.822f, 4.63f, 14.221f, 4.849f, 14.547f)
                curveTo(5.853f, 16.04f, 8.135f, 15.6f, 9.642f, 15.6f)
                curveTo(10.115f, 15.6f, 10.589f, 15.6f, 11.062f, 15.6f)
                close()
                moveTo(14.108f, 18.836f)
                curveTo(13.588f, 18.284f, 13.068f, 17.731f, 12.548f, 17.178f)
                curveTo(11.955f, 17.179f, 11.362f, 17.173f, 10.769f, 17.184f)
                curveTo(9.085f, 17.214f, 9.266f, 18.501f, 10.375f, 19.335f)
                curveTo(11.56f, 20.228f, 13.179f, 19.952f, 14.108f, 18.836f)
                close()
            }
        }.also { _belloff = it }

    /** `bell.svg` */
    val Bell: ImageVector
        get() = _bell ?: icon("Bell") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0002f, 3f)
                curveTo(14.5376f, 3f, 16.8159f, 4.60604f, 17.3477f, 7.08705f)
                curveTo(17.5007f, 7.80115f, 17.6438f, 8.57049f, 17.7567f, 9.36228f)
                curveTo(17.9489f, 10.71f, 18.8696f, 11.8232f, 19.7821f, 12.8335f)
                curveTo(21.0569f, 14.2451f, 19.4577f, 16f, 17.5556f, 16f)
                horizontalLineTo(6.4438f)
                curveTo(4.54163f, 16f, 2.94249f, 14.2451f, 4.21748f, 12.8335f)
                curveTo(5.1299f, 11.8233f, 6.05037f, 10.7102f, 6.24248f, 9.36257f)
                curveTo(6.3553f, 8.57113f, 6.49834f, 7.80212f, 6.65131f, 7.08828f)
                curveTo(7.18311f, 4.6067f, 9.46228f, 3f, 12.0002f, 3f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.9704f, 17.7529f)
                curveTo(13.8956f, 17.7516f, 14.3582f, 17.7509f, 14.6324f, 18.3139f)
                curveTo(14.9067f, 18.877f, 14.7151f, 19.1209f, 14.332f, 19.6087f)
                curveTo(13.7866f, 20.3031f, 12.942f, 20.75f, 11.991f, 20.75f)
                curveTo(11.0386f, 20.7499f, 10.1903f, 20.3045f, 9.64275f, 19.6108f)
                curveTo(9.26087f, 19.127f, 9.06994f, 18.8851f, 9.34258f, 18.3215f)
                curveTo(9.61523f, 17.7579f, 10.0761f, 17.7572f, 10.9978f, 17.7558f)
                lineTo(12.9704f, 17.7529f)
                close()
            }
        }.also { _bell = it }

    /** `bold.svg` */
    val Bold: ImageVector
        get() = _bold ?: icon("Bold") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(16.1299f, 4.15625f)
                curveTo(14.85f, 3.14529f, 13.0457f, 3.00001f, 11.2637f, 3f)
                curveTo(10.2254f, 3.00002f, 9.22198f, 3.11027f, 8.29199f, 3.31641f)
                lineTo(7.89746f, 3.41016f)
                curveTo(6.07375f, 3.87877f, 5.14269f, 5.55517f, 5.14258f, 7.08984f)
                verticalLineTo(17.5713f)
                curveTo(5.14265f, 18.7383f, 5.84512f, 19.9353f, 7.12793f, 20.3633f)
                curveTo(8.36423f, 20.7756f, 9.78107f, 21f, 11.2637f, 21f)
                curveTo(11.3363f, 21f, 11.4096f, 21.0001f, 11.4835f, 21.0001f)
                curveTo(13.1224f, 21.0013f, 15.0807f, 21.0027f, 16.6143f, 20.4404f)
                curveTo(17.4971f, 20.1167f, 18.3685f, 19.5684f, 18.9941f, 18.6455f)
                curveTo(19.6127f, 17.733f, 19.8564f, 16.6518f, 19.8564f, 15.5f)
                curveTo(19.8564f, 14.3482f, 19.6127f, 13.267f, 18.9941f, 12.3545f)
                curveTo(18.5685f, 11.7266f, 18.0276f, 11.2745f, 17.4482f, 10.9463f)
                curveTo(17.7255f, 10.137f, 17.7852f, 9.27662f, 17.7852f, 8.5f)
                curveTo(17.7852f, 7.05069f, 17.5857f, 5.30644f, 16.1299f, 4.15625f)
                close()
                moveTo(9.14258f, 15.5f)
                curveTo(9.14258f, 14.7557f, 9.659f, 14.0985f, 10.4006f, 14.036f)
                curveTo(10.6789f, 14.0126f, 10.9672f, 14f, 11.2637f, 14f)
                curveTo(13.2235f, 14f, 14.4539f, 14.0282f, 15.2373f, 14.3154f)
                curveTo(15.5473f, 14.4291f, 15.642f, 14.5373f, 15.6836f, 14.5986f)
                curveTo(15.7323f, 14.6705f, 15.8564f, 14.902f, 15.8564f, 15.5f)
                curveTo(15.8564f, 16.098f, 15.7323f, 16.3295f, 15.6836f, 16.4014f)
                curveTo(15.642f, 16.4627f, 15.5473f, 16.5709f, 15.2373f, 16.6846f)
                curveTo(14.4539f, 16.9718f, 13.2235f, 17f, 11.2637f, 17f)
                curveTo(10.9677f, 17f, 10.6794f, 16.9875f, 10.4007f, 16.964f)
                curveTo(9.65902f, 16.9015f, 9.14258f, 16.2443f, 9.14258f, 15.5f)
                close()
                moveTo(9.14258f, 8.49861f)
                curveTo(9.14258f, 7.75401f, 9.65936f, 7.09692f, 10.4014f, 7.03536f)
                curveTo(10.6803f, 7.01222f, 10.9683f, 7.00001f, 11.2637f, 7f)
                curveTo(11.9416f, 7.00001f, 12.4544f, 7.02894f, 12.8436f, 7.0804f)
                curveTo(13.0312f, 7.1052f, 13.205f, 7.18799f, 13.3524f, 7.3066f)
                curveTo(13.626f, 7.52673f, 13.7852f, 7.85898f, 13.7852f, 8.21014f)
                verticalLineTo(8.78026f)
                curveTo(13.7852f, 9.13052f, 13.6284f, 9.46239f, 13.3579f, 9.68489f)
                curveTo(13.207f, 9.809f, 13.0277f, 9.89556f, 12.834f, 9.92077f)
                curveTo(12.5696f, 9.95517f, 12.2486f, 9.97919f, 11.8584f, 9.99121f)
                lineTo(11.2637f, 10f)
                lineTo(10.7734f, 9.98828f)
                curveTo(10.6474f, 9.98242f, 10.5232f, 9.97425f, 10.401f, 9.96392f)
                curveTo(9.65908f, 9.90126f, 9.14258f, 9.24314f, 9.14258f, 8.49861f)
                close()
            }
        }.also { _bold = it }

    /** `bolt.svg` */
    val Bolt: ImageVector
        get() = _bolt ?: icon("Bolt") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.63f, 14.133f)
                curveTo(11.465f, 14.139f, 10.919f, 15.524f, 10.844f, 15.89f)
                curveTo(10.667f, 16.764f, 10.071f, 18.9f, 10.143f, 19.67f)
                curveTo(10.221f, 20.505f, 11.014f, 21.117f, 11.841f, 20.98f)
                curveTo(12.787f, 20.824f, 13.433f, 19.667f, 14.011f, 19.006f)
                curveTo(15.694f, 17.08f, 17.377f, 15.154f, 19.06f, 13.228f)
                curveTo(19.747f, 12.442f, 20.787f, 11.475f, 19.899f, 10.4f)
                curveTo(19.36f, 9.747f, 18.539f, 9.867f, 17.78f, 9.867f)
                curveTo(17.063f, 9.867f, 13.631f, 9.99f, 13.213f, 9.84f)
                curveTo(12.578f, 9.612f, 13.071f, 8.529f, 13.152f, 8.128f)
                curveTo(13.299f, 7.406f, 13.445f, 6.684f, 13.591f, 5.963f)
                curveTo(13.816f, 4.849f, 14.236f, 3.069f, 12.46f, 3.001f)
                curveTo(11.348f, 2.959f, 10.659f, 4.23f, 10.027f, 4.952f)
                curveTo(8.333f, 6.89f, 6.639f, 8.828f, 4.945f, 10.766f)
                curveTo(4.28f, 11.527f, 3.288f, 12.405f, 4.016f, 13.486f)
                curveTo(4.531f, 14.25f, 5.408f, 14.133f, 6.215f, 14.133f)
                curveTo(7.687f, 14.133f, 9.159f, 14.121f, 10.63f, 14.133f)
                close()
            }
        }.also { _bolt = it }

    /** `bookmark.svg` */
    val Bookmark: ImageVector
        get() = _bookmark ?: icon("Bookmark") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 16.7647f)
                curveTo(12.548f, 16.7647f, 15.4122f, 18.8669f, 17.0571f, 20.1092f)
                curveTo(17.6198f, 20.5343f, 18.404f, 20.2599f, 18.5179f, 19.5639f)
                curveTo(18.7378f, 18.2207f, 19f, 15.9104f, 19f, 12.5294f)
                curveTo(19f, 10.7935f, 18.9309f, 9.3398f, 18.8339f, 8.15435f)
                curveTo(18.6173f, 5.50766f, 16.8501f, 3.35738f, 14.2069f, 3.10193f)
                curveTo(13.5553f, 3.03896f, 12.8206f, 3f, 12f, 3f)
                curveTo(11.1794f, 3f, 10.4447f, 3.03896f, 9.79312f, 3.10193f)
                curveTo(7.14989f, 3.35738f, 5.38274f, 5.50766f, 5.16613f, 8.15435f)
                curveTo(5.06911f, 9.3398f, 5f, 10.7935f, 5f, 12.5294f)
                curveTo(5f, 15.9104f, 5.26216f, 18.2207f, 5.48208f, 19.5639f)
                curveTo(5.59602f, 20.2599f, 6.38016f, 20.5343f, 6.94294f, 20.1092f)
                curveTo(8.58775f, 18.8669f, 11.452f, 16.7647f, 12f, 16.7647f)
                close()
            }
        }.also { _bookmark = it }

    /** `books.svg` */
    val Books: ImageVector
        get() = _books ?: icon("Books") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(17.1211f, 4.87891f)
                curveTo(16.2424f, 4.00023f, 14.8284f, 4f, 12f, 4f)
                curveTo(9.17157f, 4f, 7.75759f, 4.00023f, 6.87891f, 4.87891f)
                curveTo(6.00023f, 5.75759f, 6f, 7.17157f, 6f, 10f)
                verticalLineTo(14f)
                curveTo(6f, 16.8284f, 6.00023f, 18.2424f, 6.87891f, 19.1211f)
                curveTo(7.75759f, 19.9998f, 9.17157f, 20f, 12f, 20f)
                curveTo(14.8284f, 20f, 16.2424f, 19.9998f, 17.1211f, 19.1211f)
                curveTo(17.4277f, 18.8145f, 17.6249f, 18.4422f, 17.7549f, 17.9678f)
                lineTo(15f, 18f)
                horizontalLineTo(9f)
                curveTo(8.44772f, 18f, 8f, 17.5523f, 8f, 17f)
                curveTo(8f, 16.4477f, 8.44772f, 16f, 9f, 16f)
                horizontalLineTo(15f)
                horizontalLineTo(17.9814f)
                curveTo(17.9988f, 15.425f, 18f, 14.7641f, 18f, 14f)
                verticalLineTo(10f)
                curveTo(18f, 7.17157f, 17.9998f, 5.75759f, 17.1211f, 4.87891f)
                close()
                moveTo(9f, 7f)
                curveTo(9f, 6.44772f, 9.44772f, 6f, 10f, 6f)
                curveTo(10.5523f, 6f, 11f, 6.44772f, 11f, 7f)
                verticalLineTo(13f)
                curveTo(11f, 13.5523f, 10.5523f, 14f, 10f, 14f)
                curveTo(9.44772f, 14f, 9f, 13.5523f, 9f, 13f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(17f, 17f)
                curveTo(17f, 16.4477f, 17.4477f, 16f, 18f, 16f)
                verticalLineTo(14f)
                curveTo(16.3431f, 14f, 15f, 15.3431f, 15f, 17f)
                curveTo(15f, 17.9705f, 15.4609f, 18.8334f, 16.1757f, 19.3818f)
                lineTo(17.3514f, 18.1485f)
                lineTo(17.5806f, 17.9081f)
                curveTo(17.2378f, 17.7495f, 17f, 17.4025f, 17f, 17f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.5806f, 17.9081f)
                lineTo(17.3514f, 18.1485f)
                lineTo(17.7501f, 17.9685f)
                curveTo(17.6913f, 17.9534f, 17.6346f, 17.9331f, 17.5806f, 17.9081f)
                close()
            }
        }.also { _books = it }

    /** `bus.svg` */
    val Bus: ImageVector
        get() = _bus ?: icon("Bus") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 2f)
                curveTo(14.6569f, 2f, 16.6136f, 2.23335f, 17.9268f, 2.47461f)
                curveTo(19.2726f, 2.7219f, 20.2781f, 3.72739f, 20.5254f, 5.07324f)
                curveTo(20.7666f, 6.38635f, 21f, 8.34315f, 21f, 11f)
                curveTo(21f, 13.6569f, 20.7666f, 15.6136f, 20.5254f, 16.9268f)
                curveTo(20.4774f, 17.1878f, 20.4005f, 17.4359f, 20.2979f, 17.668f)
                curveTo(20.1353f, 18.0356f, 19.9972f, 18.4204f, 19.9854f, 18.8223f)
                curveTo(19.9782f, 19.064f, 19.9676f, 19.2889f, 19.9541f, 19.4971f)
                curveTo(19.8674f, 20.827f, 18.969f, 21.9001f, 17.6387f, 21.9814f)
                curveTo(17.4411f, 21.9935f, 17.2283f, 22f, 17f, 22f)
                curveTo(16.7717f, 22f, 16.5589f, 21.9935f, 16.3613f, 21.9814f)
                curveTo(15.1843f, 21.9095f, 14.3471f, 21.0608f, 14.1094f, 19.9453f)
                curveTo(13.4626f, 19.9782f, 12.76f, 20f, 12f, 20f)
                curveTo(11.2396f, 20f, 10.5367f, 19.9783f, 9.88965f, 19.9453f)
                curveTo(9.65189f, 21.0607f, 8.81558f, 21.9095f, 7.63867f, 21.9814f)
                curveTo(7.44108f, 21.9935f, 7.22828f, 22f, 7f, 22f)
                curveTo(6.77172f, 22f, 6.55892f, 21.9935f, 6.36133f, 21.9814f)
                curveTo(5.03098f, 21.9001f, 4.13259f, 20.827f, 4.0459f, 19.4971f)
                curveTo(4.03236f, 19.2889f, 4.02202f, 19.064f, 4.01465f, 18.8223f)
                curveTo(4.00241f, 18.4206f, 3.8643f, 18.0356f, 3.70215f, 17.668f)
                curveTo(3.59978f, 17.4359f, 3.52256f, 17.1877f, 3.47461f, 16.9268f)
                curveTo(3.23335f, 15.6136f, 3f, 13.6569f, 3f, 11f)
                curveTo(3f, 8.34315f, 3.23335f, 6.38635f, 3.47461f, 5.07324f)
                curveTo(3.7219f, 3.72739f, 4.72739f, 2.7219f, 6.07324f, 2.47461f)
                curveTo(7.38635f, 2.23335f, 9.34315f, 2f, 12f, 2f)
                close()
                moveTo(7.5f, 15f)
                curveTo(6.63848f, 15f, 6f, 15.6385f, 6f, 16.5f)
                curveTo(6f, 17.3615f, 6.63848f, 18f, 7.5f, 18f)
                curveTo(8.36152f, 18f, 9f, 17.3615f, 9f, 16.5f)
                curveTo(9f, 15.6385f, 8.36152f, 15f, 7.5f, 15f)
                close()
                moveTo(16.5f, 15f)
                curveTo(15.6385f, 15f, 15f, 15.6385f, 15f, 16.5f)
                curveTo(15f, 17.3615f, 15.6385f, 18f, 16.5f, 18f)
                curveTo(17.3615f, 18f, 18f, 17.3615f, 18f, 16.5f)
                curveTo(18f, 15.6385f, 17.3615f, 15f, 16.5f, 15f)
                close()
                moveTo(12f, 5f)
                curveTo(10.6063f, 5f, 9.5011f, 5.06394f, 8.66699f, 5.14355f)
                curveTo(7.37411f, 5.2671f, 6.29234f, 6.09521f, 6.1084f, 7.38086f)
                curveTo(6.0434f, 7.83557f, 6f, 8.37429f, 6f, 9f)
                curveTo(6f, 9.62571f, 6.0434f, 10.1644f, 6.1084f, 10.6191f)
                curveTo(6.29234f, 11.9048f, 7.37411f, 12.7329f, 8.66699f, 12.8564f)
                curveTo(9.5011f, 12.9361f, 10.6063f, 13f, 12f, 13f)
                curveTo(13.3937f, 13f, 14.4989f, 12.9361f, 15.333f, 12.8564f)
                curveTo(16.6259f, 12.7329f, 17.7077f, 11.9048f, 17.8916f, 10.6191f)
                curveTo(17.9566f, 10.1644f, 18f, 9.62571f, 18f, 9f)
                curveTo(18f, 8.37429f, 17.9566f, 7.83557f, 17.8916f, 7.38086f)
                curveTo(17.7077f, 6.09521f, 16.6259f, 5.2671f, 15.333f, 5.14355f)
                curveTo(14.4989f, 5.06394f, 13.3937f, 5f, 12f, 5f)
                close()
            }
        }.also { _bus = it }

    /** `butterfly.svg` */
    val Butterfly: ImageVector
        get() = _butterfly ?: icon("Butterfly", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.90639f, 5.60721f)
                curveTo(5.05147f, 5.50658f, 5.20149f, 5.41643f, 5.35583f, 5.33654f)
                curveTo(8.65509f, 3.62876f, 10.9992f, 8.26021f, 10.9994f, 11.9753f)
                lineTo(10.9998f, 18.3522f)
                curveTo(10.9999f, 20.0661f, 10.1024f, 21.8571f, 8.38859f, 21.8572f)
                curveTo(5.69472f, 21.857f, 3.49999f, 20.0261f, 3.49999f, 17.3572f)
                curveTo(3.49999f, 15.6899f, 5.85002f, 15.0009f, 6.42527f, 14.2079f)
                curveTo(2f, 12.3572f, 2.55123f, 7.24111f, 4.90639f, 5.60721f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.0936f, 5.60721f)
                curveTo(18.9485f, 5.50658f, 18.7985f, 5.41643f, 18.6442f, 5.33654f)
                curveTo(15.3449f, 3.62876f, 13.0008f, 8.26021f, 13.0006f, 11.9753f)
                lineTo(13.0002f, 18.3522f)
                curveTo(13.0001f, 20.0661f, 13.8976f, 21.8571f, 15.6114f, 21.8572f)
                curveTo(18.3053f, 21.857f, 20.5f, 20.0261f, 20.5f, 17.3572f)
                curveTo(20.5f, 15.6899f, 18.15f, 15.0009f, 17.5747f, 14.2079f)
                curveTo(22f, 12.3572f, 21.4488f, 7.24111f, 19.0936f, 5.60721f)
                close()
            }
        }.also { _butterfly = it }

    /** `calendar.svg` */
    val Calendar: ImageVector
        get() = _calendar ?: icon("Calendar") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3f, 6.125f)
                curveTo(3f, 4.39911f, 4.39911f, 3f, 6.125f, 3f)
                horizontalLineTo(17.875f)
                curveTo(19.6009f, 3f, 21f, 4.39911f, 21f, 6.125f)
                curveTo(21f, 7.16053f, 20.1605f, 8f, 19.125f, 8f)
                horizontalLineTo(4.875f)
                curveTo(3.83947f, 8f, 3f, 7.16053f, 3f, 6.125f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.1738f, 10.0049f)
                curveTo(19.6939f, 10.0931f, 20.9069f, 11.3061f, 20.9951f, 12.8262f)
                curveTo(20.9979f, 12.8742f, 20.9965f, 12.9274f, 20.9971f, 13f)
                horizontalLineTo(17f)
                curveTo(14.7909f, 13f, 13f, 14.7909f, 13f, 17f)
                verticalLineTo(20.9893f)
                curveTo(12.6268f, 20.9985f, 12.1964f, 21f, 11.6865f, 21f)
                horizontalLineTo(9.28613f)
                curveTo(7.15368f, 21f, 6.08721f, 20.9996f, 5.26465f, 20.6035f)
                curveTo(4.44822f, 20.2103f, 3.78966f, 19.5518f, 3.39648f, 18.7354f)
                curveTo(3.00036f, 17.9128f, 3f, 16.8463f, 3f, 14.7139f)
                curveTo(3f, 13.1148f, 2.99981f, 12.3151f, 3.29688f, 11.6982f)
                curveTo(3.59175f, 11.0859f, 4.08592f, 10.5918f, 4.69824f, 10.2969f)
                curveTo(5.31511f, 9.99981f, 6.1148f, 10f, 7.71387f, 10f)
                horizontalLineTo(17.7793f)
                curveTo(17.9843f, 10f, 18.0872f, 9.99986f, 18.1738f, 10.0049f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17f, 15f)
                horizontalLineTo(20.6396f)
                curveTo(20.4588f, 15.3973f, 20.2137f, 15.7662f, 19.9092f, 16.0889f)
                curveTo(19.8695f, 16.1309f, 19.8269f, 16.1731f, 19.7422f, 16.2578f)
                lineTo(17.3428f, 18.6572f)
                curveTo(16.2546f, 19.7454f, 15.677f, 20.318f, 15f, 20.6357f)
                verticalLineTo(17f)
                curveTo(15f, 15.9643f, 15.7872f, 15.113f, 16.7959f, 15.0107f)
                lineTo(17f, 15f)
                close()
            }
        }.also { _calendar = it }

    /** `camera.svg` */
    val Camera: ImageVector
        get() = _camera ?: icon("Camera") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 11f)
                curveTo(13.1046f, 11f, 14f, 11.8954f, 14f, 13f)
                curveTo(14f, 14.1046f, 13.1046f, 15f, 12f, 15f)
                curveTo(10.8954f, 15f, 10f, 14.1046f, 10f, 13f)
                curveTo(10f, 11.8954f, 10.8954f, 11f, 12f, 11f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 4f)
                curveTo(13.7301f, 4f, 15.1033f, 4.85257f, 15.9629f, 6.15332f)
                curveTo(15.9291f, 6.1501f, 15.8953f, 6.14626f, 15.8613f, 6.14355f)
                curveTo(18.5353f, 6.35649f, 20.6727f, 8.18065f, 20.9092f, 10.8525f)
                curveTo(20.9655f, 11.4892f, 21f, 12.2045f, 21f, 13f)
                curveTo(21f, 13.7955f, 20.9655f, 14.5108f, 20.9092f, 15.1475f)
                curveTo(20.6727f, 17.8194f, 18.5353f, 19.6435f, 15.8613f, 19.8564f)
                curveTo(14.7934f, 19.9415f, 13.5097f, 20f, 12f, 20f)
                curveTo(10.4903f, 20f, 9.20664f, 19.9415f, 8.13867f, 19.8564f)
                curveTo(5.46472f, 19.6435f, 3.32734f, 17.8194f, 3.09082f, 15.1475f)
                curveTo(3.03451f, 14.5108f, 3f, 13.7955f, 3f, 13f)
                curveTo(3f, 12.2045f, 3.03451f, 11.4892f, 3.09082f, 10.8525f)
                curveTo(3.32734f, 8.18065f, 5.46472f, 6.35649f, 8.13867f, 6.14355f)
                curveTo(8.10438f, 6.14629f, 8.07025f, 6.15006f, 8.03613f, 6.15332f)
                curveTo(8.89575f, 4.85232f, 10.2697f, 4f, 12f, 4f)
                close()
                moveTo(12f, 9f)
                curveTo(9.79086f, 9f, 8f, 10.7909f, 8f, 13f)
                curveTo(8f, 15.2091f, 9.79086f, 17f, 12f, 17f)
                curveTo(14.2091f, 17f, 16f, 15.2091f, 16f, 13f)
                curveTo(16f, 10.7909f, 14.2091f, 9f, 12f, 9f)
                close()
            }
        }.also { _camera = it }

    /** `car.svg` */
    val Car: ImageVector
        get() = _car ?: icon("Car") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(13.2383f, 3.0022f)
                curveTo(13.9573f, 3.00672f, 14.4041f, 3.02457f, 14.8027f, 3.09692f)
                curveTo(16.9758f, 3.49147f, 18.7569f, 5.04789f, 19.4385f, 7.14868f)
                curveTo(19.6051f, 7.66242f, 19.6875f, 8.27451f, 19.8525f, 9.49731f)
                curveTo(19.9614f, 10.3042f, 20.0415f, 10.9022f, 20.0869f, 11.3801f)
                curveTo(21.2222f, 11.9588f, 22f, 13.1386f, 22f, 14.5002f)
                curveTo(21.9999f, 15.8962f, 21.1822f, 17.1006f, 20f, 17.6624f)
                verticalLineTo(18.5002f)
                curveTo(20f, 18.9645f, 20.0003f, 19.1968f, 19.9619f, 19.3899f)
                curveTo(19.8041f, 20.1831f, 19.1838f, 20.8032f, 18.3906f, 20.9612f)
                curveTo(18.1974f, 20.9996f, 17.9647f, 21.0002f, 17.5f, 21.0002f)
                curveTo(17.0353f, 21.0002f, 16.8026f, 20.9996f, 16.6094f, 20.9612f)
                curveTo(15.8162f, 20.8032f, 15.1959f, 20.1831f, 15.0381f, 19.3899f)
                curveTo(14.9997f, 19.1968f, 15f, 18.9645f, 15f, 18.5002f)
                verticalLineTo(18.0002f)
                horizontalLineTo(9f)
                verticalLineTo(18.5002f)
                curveTo(9f, 18.9645f, 9.00027f, 19.1968f, 8.96191f, 19.3899f)
                curveTo(8.80413f, 20.1831f, 8.18377f, 20.8032f, 7.39062f, 20.9612f)
                curveTo(7.19743f, 20.9996f, 6.96466f, 21.0002f, 6.5f, 21.0002f)
                curveTo(6.03534f, 21.0002f, 5.80257f, 20.9996f, 5.60938f, 20.9612f)
                curveTo(4.81623f, 20.8032f, 4.19587f, 20.1831f, 4.03809f, 19.3899f)
                curveTo(3.99973f, 19.1968f, 4f, 18.9645f, 4f, 18.5002f)
                verticalLineTo(17.6624f)
                curveTo(2.81777f, 17.1006f, 2.00009f, 15.8962f, 2f, 14.5002f)
                curveTo(2f, 13.1381f, 2.77811f, 11.9576f, 3.91406f, 11.3792f)
                curveTo(3.93763f, 11.1321f, 3.96939f, 10.8529f, 4.01074f, 10.5295f)
                lineTo(4.14746f, 9.49731f)
                curveTo(4.29187f, 8.4273f, 4.37324f, 7.82488f, 4.50293f, 7.34692f)
                lineTo(4.56152f, 7.14868f)
                curveTo(5.20056f, 5.17906f, 6.80607f, 3.68753f, 8.79492f, 3.18384f)
                lineTo(9.19727f, 3.09692f)
                curveTo(9.72875f, 3.00044f, 10.3459f, 3.00024f, 11.5801f, 3.00024f)
                horizontalLineTo(12.4199f)
                lineTo(13.2383f, 3.0022f)
                close()
                moveTo(7.5f, 13.0002f)
                curveTo(6.63848f, 13.0002f, 6f, 13.6387f, 6f, 14.5002f)
                curveTo(6.00012f, 15.3616f, 6.63856f, 16.0002f, 7.5f, 16.0002f)
                curveTo(8.36144f, 16.0002f, 8.99988f, 15.3616f, 9f, 14.5002f)
                curveTo(9f, 13.6387f, 8.36152f, 13.0002f, 7.5f, 13.0002f)
                close()
                moveTo(16.5f, 13.0002f)
                curveTo(15.6385f, 13.0002f, 15f, 13.6387f, 15f, 14.5002f)
                curveTo(15.0001f, 15.3616f, 15.6386f, 16.0002f, 16.5f, 16.0002f)
                curveTo(17.3614f, 16.0002f, 17.9999f, 15.3616f, 18f, 14.5002f)
                curveTo(18f, 13.6387f, 17.3615f, 13.0002f, 16.5f, 13.0002f)
                close()
                moveTo(11.5801f, 6.50024f)
                curveTo(10.1993f, 6.50025f, 9.96695f, 6.51402f, 9.82227f, 6.54028f)
                curveTo(8.91691f, 6.70473f, 8.1746f, 7.35349f, 7.89062f, 8.22876f)
                curveTo(7.84529f, 8.36866f, 7.80072f, 8.59798f, 7.61621f, 9.96509f)
                curveTo(7.55914f, 10.388f, 7.515f, 10.727f, 7.48047f, 11.0002f)
                horizontalLineTo(16.5195f)
                curveTo(16.485f, 10.727f, 16.4409f, 10.388f, 16.3838f, 9.96509f)
                curveTo(16.1993f, 8.59798f, 16.1547f, 8.36866f, 16.1094f, 8.22876f)
                curveTo(15.8254f, 7.35349f, 15.0831f, 6.70473f, 14.1777f, 6.54028f)
                curveTo(14.0331f, 6.51402f, 13.8007f, 6.50025f, 12.4199f, 6.50024f)
                horizontalLineTo(11.5801f)
                close()
            }
        }.also { _car = it }

    /** `card.svg` */
    val Card: ImageVector
        get() = _card ?: icon("Card") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(19f, 11f)
                curveTo(19.9428f, 11f, 20.4142f, 11f, 20.7071f, 11.2929f)
                curveTo(21f, 11.5858f, 21f, 12.0572f, 21f, 13f)
                curveTo(21f, 15.8284f, 20.9998f, 17.2424f, 20.1211f, 18.1211f)
                curveTo(19.2424f, 18.9998f, 17.8284f, 19f, 15f, 19f)
                horizontalLineTo(9f)
                curveTo(6.17157f, 19f, 4.75759f, 18.9998f, 3.87891f, 18.1211f)
                curveTo(3.00023f, 17.2424f, 3f, 15.8284f, 3f, 13f)
                curveTo(3f, 12.0572f, 3f, 11.5858f, 3.29289f, 11.2929f)
                curveTo(3.58579f, 11f, 4.05719f, 11f, 5f, 11f)
                horizontalLineTo(19f)
                close()
                moveTo(6.59961f, 13f)
                curveTo(6.48646f, 13f, 6.30128f, 12.9976f, 6.1377f, 13.0195f)
                curveTo(5.94511f, 13.0454f, 5.64156f, 13.1202f, 5.38086f, 13.3809f)
                curveTo(5.12016f, 13.6416f, 5.04542f, 13.9451f, 5.01953f, 14.1377f)
                curveTo(4.99756f, 14.3013f, 5f, 14.4865f, 5f, 14.5996f)
                verticalLineTo(15.4004f)
                curveTo(5f, 15.5135f, 4.99756f, 15.6987f, 5.01953f, 15.8623f)
                curveTo(5.04542f, 16.0549f, 5.12016f, 16.3584f, 5.38086f, 16.6191f)
                curveTo(5.64156f, 16.8798f, 5.94511f, 16.9546f, 6.1377f, 16.9805f)
                curveTo(6.30128f, 17.0024f, 6.48646f, 17f, 6.59961f, 17f)
                horizontalLineTo(9.40039f)
                curveTo(9.51354f, 17f, 9.69872f, 17.0024f, 9.8623f, 16.9805f)
                curveTo(10.0549f, 16.9546f, 10.3584f, 16.8798f, 10.6191f, 16.6191f)
                curveTo(10.8798f, 16.3584f, 10.9546f, 16.0549f, 10.9805f, 15.8623f)
                curveTo(11.0024f, 15.6987f, 11f, 15.5135f, 11f, 15.4004f)
                verticalLineTo(14.5996f)
                curveTo(11f, 14.4865f, 11.0024f, 14.3013f, 10.9805f, 14.1377f)
                curveTo(10.9546f, 13.9451f, 10.8798f, 13.6416f, 10.6191f, 13.3809f)
                curveTo(10.3584f, 13.1202f, 10.0549f, 13.0454f, 9.8623f, 13.0195f)
                curveTo(9.69872f, 12.9976f, 9.51354f, 13f, 9.40039f, 13f)
                horizontalLineTo(6.59961f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15f, 5f)
                curveTo(17.8284f, 5f, 19.2424f, 5.00023f, 20.1211f, 5.87891f)
                curveTo(20.4118f, 6.16964f, 20.6064f, 6.51896f, 20.7365f, 6.95873f)
                curveTo(20.9808f, 7.78413f, 21.103f, 8.19682f, 20.803f, 8.59841f)
                curveTo(20.5031f, 9f, 19.9758f, 9f, 18.9213f, 9f)
                horizontalLineTo(5.07874f)
                curveTo(4.0242f, 9f, 3.49693f, 9f, 3.19698f, 8.59841f)
                curveTo(2.89703f, 8.19682f, 3.01918f, 7.78413f, 3.26348f, 6.95873f)
                curveTo(3.39364f, 6.51896f, 3.58817f, 6.16964f, 3.87891f, 5.87891f)
                curveTo(4.75759f, 5.00023f, 6.17157f, 5f, 9f, 5f)
                horizontalLineTo(15f)
                close()
            }
        }.also { _card = it }

    /** `chair.svg` */
    val Chair: ImageVector
        get() = _chair ?: icon("Chair", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17f, 14.4286f)
                curveTo(18.6569f, 14.4286f, 20f, 15.7717f, 20f, 17.4286f)
                verticalLineTo(19.9286f)
                curveTo(20f, 20.757f, 19.3284f, 21.4286f, 18.5f, 21.4286f)
                curveTo(17.6716f, 21.4286f, 17f, 20.757f, 17f, 19.9286f)
                verticalLineTo(17.4286f)
                horizontalLineTo(7f)
                verticalLineTo(19.9286f)
                curveTo(7f, 20.757f, 6.32843f, 21.4286f, 5.5f, 21.4286f)
                curveTo(4.67157f, 21.4286f, 4f, 20.757f, 4f, 19.9286f)
                verticalLineTo(17.4286f)
                curveTo(4f, 15.7717f, 5.34315f, 14.4286f, 7f, 14.4286f)
                horizontalLineTo(17f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 3.42859f)
                curveTo(16.2834f, 3.42859f, 17.64f, 6.42092f, 17.9333f, 10.4292f)
                curveTo(18.0139f, 11.5308f, 17.1046f, 12.4286f, 16f, 12.4286f)
                horizontalLineTo(8f)
                curveTo(6.89543f, 12.4286f, 5.98612f, 11.5308f, 6.06672f, 10.4292f)
                curveTo(6.35996f, 6.42092f, 7.7166f, 3.42859f, 12f, 3.42859f)
                close()
            }
        }.also { _chair = it }

    /** `check-circle.svg` */
    val CheckCircle: ImageVector
        get() = _checkcircle ?: icon("CheckCircle") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(20.923f, 10.825f)
                curveTo(20.277f, 5.929f, 15.722f, 2.431f, 10.825f, 3.077f)
                curveTo(5.929f, 3.723f, 2.431f, 8.278f, 3.077f, 13.175f)
                curveTo(3.723f, 18.071f, 8.278f, 21.569f, 13.175f, 20.923f)
                curveTo(18.071f, 20.277f, 21.569f, 15.722f, 20.923f, 10.825f)
                close()
                moveTo(10.758f, 13.887f)
                lineTo(14.303f, 9.149f)
                curveTo(14.707f, 8.609f, 15.05f, 7.977f, 15.836f, 8.159f)
                curveTo(16.047f, 8.208f, 16.258f, 8.321f, 16.405f, 8.483f)
                curveTo(17.126f, 9.277f, 16.512f, 9.873f, 15.98f, 10.496f)
                lineTo(12.434f, 14.645f)
                lineTo(11.789f, 15.399f)
                curveTo(11.498f, 15.739f, 11.237f, 16.114f, 10.736f, 16.065f)
                curveTo(10.326f, 16.025f, 10.042f, 15.701f, 9.748f, 15.447f)
                lineTo(7.965f, 13.909f)
                curveTo(7.651f, 13.637f, 7.317f, 13.39f, 7.283f, 12.942f)
                curveTo(7.226f, 12.192f, 8.029f, 11.516f, 8.754f, 11.769f)
                curveTo(9.144f, 11.905f, 9.385f, 12.296f, 9.642f, 12.594f)
                lineTo(10.758f, 13.887f)
                close()
            }
        }.also { _checkcircle = it }

    /** `check.svg` */
    val Check: ImageVector
        get() = _check ?: icon("Check") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.9531f, 3.99225f)
                curveTo(19.48f, 3.9335f, 20.0214f, 4.09638f, 20.4492f, 4.43854f)
                curveTo(20.8769f, 4.78081f, 21.1545f, 5.27298f, 21.2129f, 5.79987f)
                curveTo(21.2716f, 6.32695f, 21.1064f, 6.84596f, 20.7617f, 7.24908f)
                curveTo(20.5953f, 7.44382f, 20.4282f, 7.63931f, 20.2617f, 7.83405f)
                curveTo(17.2647f, 11.3402f, 14.2675f, 14.8465f, 11.2705f, 18.3526f)
                curveTo(11.1041f, 18.5473f, 10.937f, 18.7428f, 10.7705f, 18.9376f)
                curveTo(10.52f, 19.23f, 10.1569f, 19.4123f, 9.76758f, 19.4493f)
                curveTo(9.50945f, 19.4735f, 9.25416f, 19.4313f, 9.02344f, 19.3311f)
                curveTo(8.84537f, 19.272f, 8.67957f, 19.1816f, 8.53906f, 19.0606f)
                curveTo(8.45329f, 18.9866f, 8.36702f, 18.9129f, 8.28125f, 18.8389f)
                curveTo(6.73535f, 17.5051f, 5.18946f, 16.1708f, 3.64356f, 14.837f)
                curveTo(3.55775f, 14.7629f, 3.47155f, 14.6884f, 3.38574f, 14.6143f)
                curveTo(2.98278f, 14.2673f, 2.74666f, 13.7828f, 2.74707f, 13.252f)
                curveTo(2.7467f, 12.7223f, 2.98292f, 12.1892f, 3.38574f, 11.7862f)
                curveTo(3.78869f, 11.3833f, 4.32181f, 11.1482f, 4.85156f, 11.1485f)
                curveTo(5.38243f, 11.148f, 5.86681f, 11.3832f, 6.21387f, 11.7862f)
                curveTo(6.28792f, 11.872f, 6.36247f, 11.9582f, 6.43652f, 12.044f)
                curveTo(7.4622f, 13.2328f, 8.48806f, 14.4216f, 9.51367f, 15.6104f)
                curveTo(12.0681f, 12.1955f, 14.6234f, 8.78117f, 17.1777f, 5.36627f)
                curveTo(17.3311f, 5.16129f, 17.4844f, 4.95602f, 17.6377f, 4.75104f)
                curveTo(17.9553f, 4.32607f, 18.426f, 4.05079f, 18.9531f, 3.99225f)
                close()
            }
        }.also { _check = it }

    /** `chevron-down.svg` */
    val ChevronDown: ImageVector
        get() = _chevrondown ?: icon("ChevronDown") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.5607f, 10.1964f)
                curveTo(20.1464f, 9.61062f, 20.1464f, 8.66109f, 19.5607f, 8.07531f)
                curveTo(18.9749f, 7.48965f, 18.0253f, 7.48957f, 17.4396f, 8.07531f)
                lineTo(12.1359f, 13.379f)
                lineTo(6.83312f, 8.07531f)
                curveTo(6.2474f, 7.48959f, 5.29783f, 7.48972f, 4.71203f, 8.07531f)
                curveTo(4.12624f, 8.6611f, 4.12624f, 9.61062f, 4.71203f, 10.1964f)
                lineTo(11.0753f, 16.5607f)
                curveTo(11.6611f, 17.1464f, 12.6116f, 17.1464f, 13.1974f, 16.5607f)
                lineTo(19.5607f, 10.1964f)
                close()
            }
        }.also { _chevrondown = it }

    /** `chevron-left.svg` */
    val ChevronLeft: ImageVector
        get() = _chevronleft ?: icon("ChevronLeft") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.8037f, 4.43946f)
                curveTo(13.3895f, 3.85368f, 14.339f, 3.85367f, 14.9248f, 4.43946f)
                curveTo(15.5105f, 5.02525f, 15.5106f, 5.97481f, 14.9248f, 6.56055f)
                lineTo(9.6211f, 11.8643f)
                lineTo(14.9248f, 17.167f)
                curveTo(15.5105f, 17.7527f, 15.5104f, 18.7023f, 14.9248f, 19.2881f)
                curveTo(14.339f, 19.8739f, 13.3895f, 19.8739f, 12.8037f, 19.2881f)
                lineTo(6.43946f, 12.9248f)
                curveTo(5.85368f, 12.339f, 5.85368f, 11.3885f, 6.43946f, 10.8027f)
                lineTo(12.8037f, 4.43946f)
                close()
            }
        }.also { _chevronleft = it }

    /** `chevron-right.svg` */
    val ChevronRight: ImageVector
        get() = _chevronright ?: icon("ChevronRight") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.5605f, 4.43946f)
                curveTo(9.97469f, 3.85368f, 9.02517f, 3.85367f, 8.43938f, 4.43946f)
                curveTo(7.85372f, 5.02525f, 7.85365f, 5.97481f, 8.43938f, 6.56055f)
                lineTo(13.7431f, 11.8643f)
                lineTo(8.43938f, 17.167f)
                curveTo(7.85366f, 17.7527f, 7.8538f, 18.7023f, 8.43938f, 19.2881f)
                curveTo(9.02517f, 19.8739f, 9.97469f, 19.8739f, 10.5605f, 19.2881f)
                lineTo(16.9247f, 12.9248f)
                curveTo(17.5105f, 12.339f, 17.5105f, 11.3885f, 16.9247f, 10.8027f)
                lineTo(10.5605f, 4.43946f)
                close()
            }
        }.also { _chevronright = it }

    /** `chevron-up.svg` */
    val ChevronUp: ImageVector
        get() = _chevronup ?: icon("ChevronUp") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.5607f, 14.4396f)
                curveTo(20.1464f, 15.0254f, 20.1464f, 15.975f, 19.5607f, 16.5607f)
                curveTo(18.9749f, 17.1464f, 18.0253f, 17.1465f, 17.4396f, 16.5607f)
                lineTo(12.1359f, 11.257f)
                lineTo(6.83312f, 16.5607f)
                curveTo(6.2474f, 17.1465f, 5.29783f, 17.1463f, 4.71203f, 16.5607f)
                curveTo(4.12624f, 15.975f, 4.12624f, 15.0254f, 4.71203f, 14.4396f)
                lineTo(11.0753f, 8.07539f)
                curveTo(11.6611f, 7.4896f, 12.6116f, 7.4896f, 13.1974f, 8.07539f)
                lineTo(19.5607f, 14.4396f)
                close()
            }
        }.also { _chevronup = it }

    /** `clock.svg` */
    val Clock: ImageVector
        get() = _clock ?: icon("Clock") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.00046f)
                curveTo(16.9706f, 3.00046f, 21f, 7.02989f, 21f, 12.0005f)
                curveTo(20.9998f, 16.9708f, 16.9704f, 21.0005f, 12f, 21.0005f)
                curveTo(7.02959f, 21.0005f, 3.00024f, 16.9708f, 3f, 12.0005f)
                curveTo(3f, 7.02989f, 7.02944f, 3.00046f, 12f, 3.00046f)
                close()
                moveTo(12f, 6.00046f)
                curveTo(11.4477f, 6.00046f, 11f, 6.44817f, 11f, 7.00046f)
                verticalLineTo(10.9301f)
                curveTo(10.9998f, 11.2643f, 10.8327f, 11.5768f, 10.5547f, 11.7622f)
                lineTo(8.44531f, 13.1684f)
                curveTo(7.98595f, 13.4748f, 7.86166f, 14.0957f, 8.16797f, 14.5551f)
                curveTo(8.47435f, 15.0143f, 9.09528f, 15.1386f, 9.55469f, 14.8325f)
                lineTo(11.6641f, 13.4262f)
                curveTo(12.4985f, 12.8699f, 12.9998f, 11.933f, 13f, 10.9301f)
                verticalLineTo(7.00046f)
                curveTo(13f, 6.44817f, 12.5523f, 6.00046f, 12f, 6.00046f)
                close()
            }
        }.also { _clock = it }

    /** `cloud-sending.svg` */
    val CloudSending: ImageVector
        get() = _cloudsending ?: icon("CloudSending") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13f, 5f)
                curveTo(15.7614f, 5f, 18f, 7.23858f, 18f, 10f)
                curveTo(18f, 10.7232f, 17.8446f, 11.4096f, 17.5684f, 12.0303f)
                curveTo(17.7093f, 12.01f, 17.8535f, 12f, 18f, 12f)
                curveTo(19.6569f, 12f, 21f, 13.3431f, 21f, 15f)
                curveTo(21f, 16.6569f, 19.6569f, 18f, 18f, 18f)
                horizontalLineTo(12.8633f)
                curveTo(12.8591f, 17.9152f, 12.8547f, 17.8299f, 12.8506f, 17.7451f)
                curveTo(12.7815f, 16.3378f, 12.7135f, 14.9298f, 12.6445f, 13.5225f)
                lineTo(14.583f, 15.4619f)
                curveTo(14.8759f, 15.7548f, 15.3507f, 15.7547f, 15.6436f, 15.4619f)
                curveTo(15.9364f, 15.169f, 15.9364f, 14.6943f, 15.6436f, 14.4014f)
                lineTo(12.4619f, 11.2197f)
                curveTo(12.169f, 10.927f, 11.6942f, 10.9269f, 11.4014f, 11.2197f)
                lineTo(8.21973f, 14.4014f)
                curveTo(7.9269f, 14.6942f, 7.92704f, 15.169f, 8.21973f, 15.4619f)
                curveTo(8.51263f, 15.7547f, 8.98741f, 15.7548f, 9.28027f, 15.4619f)
                lineTo(11.0762f, 13.666f)
                curveTo(11.0095f, 15.0257f, 10.9427f, 16.3855f, 10.876f, 17.7451f)
                curveTo(10.8718f, 17.8299f, 10.8674f, 17.9152f, 10.8633f, 18f)
                horizontalLineTo(7.5f)
                curveTo(5.01472f, 18f, 3f, 15.9853f, 3f, 13.5f)
                curveTo(3f, 11.0147f, 5.01472f, 9f, 7.5f, 9f)
                curveTo(7.701f, 9f, 7.89875f, 9.0145f, 8.09277f, 9.04004f)
                curveTo(8.5405f, 6.73795f, 10.567f, 5f, 13f, 5f)
                close()
            }
        }.also { _cloudsending = it }

    /** `cloud.svg` */
    val Cloud: ImageVector
        get() = _cloud ?: icon("Cloud") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13f, 5f)
                curveTo(15.7614f, 5f, 18f, 7.23858f, 18f, 10f)
                curveTo(18f, 10.7232f, 17.8446f, 11.4096f, 17.5684f, 12.0303f)
                curveTo(17.7093f, 12.01f, 17.8535f, 12f, 18f, 12f)
                curveTo(19.6569f, 12f, 21f, 13.3431f, 21f, 15f)
                curveTo(21f, 16.6569f, 19.6569f, 18f, 18f, 18f)
                horizontalLineTo(7.5f)
                curveTo(5.01472f, 18f, 3f, 15.9853f, 3f, 13.5f)
                curveTo(3f, 11.0147f, 5.01472f, 9f, 7.5f, 9f)
                curveTo(7.701f, 9f, 7.89875f, 9.0145f, 8.09277f, 9.04004f)
                curveTo(8.5405f, 6.73795f, 10.567f, 5f, 13f, 5f)
                close()
            }
        }.also { _cloud = it }

    /** `code.svg` */
    val Code: ImageVector
        get() = _code ?: icon("Code") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.89844f, 4.00888f)
                curveTo(8.41797f, 3.90461f, 8.98572f, 4.02996f, 9.45801f, 4.34482f)
                curveTo(9.93011f, 4.65974f, 10.2637f, 5.13577f, 10.3672f, 5.65537f)
                curveTo(10.4715f, 6.17558f, 10.3378f, 6.6978f, 10.0127f, 7.11826f)
                curveTo(9.93916f, 7.21355f, 9.86552f, 7.3091f, 9.79199f, 7.40439f)
                curveTo(8.60774f, 8.93905f, 7.42354f, 10.4742f, 6.23926f, 12.0089f)
                curveTo(7.42347f, 13.5434f, 8.60781f, 15.0788f, 9.79199f, 16.6134f)
                curveTo(9.86545f, 16.7086f, 9.93924f, 16.8043f, 10.0127f, 16.8995f)
                curveTo(10.3376f, 17.32f, 10.4716f, 17.8422f, 10.3672f, 18.3624f)
                curveTo(10.2636f, 18.882f, 9.93018f, 19.3581f, 9.45801f, 19.6729f)
                curveTo(8.9858f, 19.9877f, 8.41788f, 20.1131f, 7.89844f, 20.0089f)
                curveTo(7.37808f, 19.9052f, 6.94777f, 19.5799f, 6.68457f, 19.1183f)
                curveTo(6.62496f, 19.0138f, 6.5645f, 18.9092f, 6.50488f, 18.8048f)
                curveTo(5.42979f, 16.9218f, 4.35439f, 15.0374f, 3.2793f, 13.1544f)
                curveTo(3.21976f, 13.0501f, 3.16012f, 12.9452f, 3.10059f, 12.8409f)
                curveTo(2.99425f, 12.6543f, 2.93402f, 12.4428f, 2.91895f, 12.2257f)
                verticalLineTo(11.7901f)
                curveTo(2.9341f, 11.5735f, 2.99449f, 11.3632f, 3.10059f, 11.1769f)
                curveTo(3.16018f, 11.0725f, 3.21971f, 10.9678f, 3.2793f, 10.8634f)
                curveTo(4.35444f, 8.98025f, 5.42974f, 7.09611f, 6.50488f, 5.21298f)
                curveTo(6.56456f, 5.10847f, 6.6249f, 5.00402f, 6.68457f, 4.89951f)
                curveTo(6.94774f, 4.43754f, 7.37788f, 4.1126f, 7.89844f, 4.00888f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.9395f, 4.34482f)
                curveTo(14.4118f, 4.02991f, 14.9794f, 3.90451f, 15.499f, 4.00888f)
                curveTo(16.0195f, 4.11266f, 16.4498f, 4.43761f, 16.7129f, 4.89951f)
                curveTo(16.7725f, 5.0039f, 16.833f, 5.10859f, 16.8926f, 5.21298f)
                curveTo(17.9677f, 7.09599f, 19.0431f, 8.98037f, 20.1182f, 10.8634f)
                curveTo(20.1777f, 10.9676f, 20.2374f, 11.0726f, 20.2969f, 11.1769f)
                curveTo(20.4381f, 11.4251f, 20.4979f, 11.7166f, 20.4785f, 12.0079f)
                curveTo(20.4981f, 12.2997f, 20.4385f, 12.5923f, 20.2969f, 12.8409f)
                curveTo(20.2373f, 12.9452f, 20.1777f, 13.0501f, 20.1182f, 13.1544f)
                curveTo(19.0431f, 15.0374f, 17.9677f, 16.9217f, 16.8926f, 18.8048f)
                curveTo(16.833f, 18.9092f, 16.7725f, 19.0138f, 16.7129f, 19.1183f)
                curveTo(16.4497f, 19.5799f, 16.0193f, 19.9052f, 15.499f, 20.0089f)
                curveTo(14.9796f, 20.1132f, 14.4117f, 19.9876f, 13.9395f, 19.6729f)
                curveTo(13.4673f, 19.3582f, 13.1339f, 18.8819f, 13.0303f, 18.3624f)
                curveTo(12.9258f, 17.8421f, 13.0598f, 17.3201f, 13.3848f, 16.8995f)
                curveTo(13.4583f, 16.8043f, 13.532f, 16.7086f, 13.6055f, 16.6134f)
                curveTo(14.7897f, 15.0788f, 15.974f, 13.5435f, 17.1582f, 12.0089f)
                curveTo(15.9739f, 10.4743f, 14.7897f, 8.93902f, 13.6055f, 7.40439f)
                curveTo(13.532f, 7.3092f, 13.4582f, 7.21345f, 13.3848f, 7.11826f)
                curveTo(13.0597f, 6.69783f, 12.9261f, 6.17556f, 13.0303f, 5.65537f)
                curveTo(13.1338f, 5.13567f, 13.4672f, 4.65974f, 13.9395f, 4.34482f)
                close()
            }
        }.also { _code = it }

    /** `coefficient.svg` */
    val Coefficient: ImageVector
        get() = _coefficient ?: icon("Coefficient", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.42902f)
                curveTo(16.9706f, 3.42902f, 21f, 7.45845f, 21f, 12.429f)
                curveTo(20.9998f, 17.3994f, 16.9704f, 21.429f, 12f, 21.429f)
                curveTo(7.02959f, 21.429f, 3.00024f, 17.3994f, 3f, 12.429f)
                curveTo(3f, 7.45845f, 7.02944f, 3.42902f, 12f, 3.42902f)
                close()
                moveTo(16f, 15.429f)
                curveTo(15.4477f, 15.429f, 15f, 15.8767f, 15f, 16.429f)
                curveTo(15.0002f, 16.9811f, 15.4479f, 17.429f, 16f, 17.429f)
                curveTo(16.5521f, 17.429f, 16.9998f, 16.9811f, 17f, 16.429f)
                curveTo(17f, 15.8767f, 16.5523f, 15.429f, 16f, 15.429f)
                close()
                moveTo(12.707f, 10.722f)
                curveTo(12.3165f, 10.3315f, 11.6835f, 10.3315f, 11.293f, 10.722f)
                lineTo(9.5f, 12.515f)
                lineTo(7.70703f, 10.722f)
                curveTo(7.31651f, 10.3315f, 6.68349f, 10.3315f, 6.29297f, 10.722f)
                curveTo(5.90267f, 11.1125f, 5.90252f, 11.7456f, 6.29297f, 12.136f)
                lineTo(8.08594f, 13.929f)
                lineTo(6.29297f, 15.722f)
                curveTo(5.90269f, 16.1125f, 5.90254f, 16.7456f, 6.29297f, 17.136f)
                curveTo(6.68343f, 17.5263f, 7.31656f, 17.5263f, 7.70703f, 17.136f)
                lineTo(9.5f, 15.3431f)
                lineTo(11.293f, 17.136f)
                curveTo(11.6834f, 17.5263f, 12.3166f, 17.5263f, 12.707f, 17.136f)
                curveTo(13.0975f, 16.7456f, 13.0973f, 16.1125f, 12.707f, 15.722f)
                lineTo(10.9141f, 13.929f)
                lineTo(12.707f, 12.136f)
                curveTo(13.0975f, 11.7456f, 13.0973f, 11.1125f, 12.707f, 10.722f)
                close()
            }
        }.also { _coefficient = it }

    /** `color-theme.svg` */
    val ColorTheme: ImageVector
        get() = _colortheme ?: icon("ColorTheme") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 2f)
                curveTo(17.5228f, 2f, 22f, 6.47715f, 22f, 12f)
                curveTo(22f, 17.5228f, 17.5228f, 22f, 12f, 22f)
                curveTo(6.47715f, 22f, 2f, 17.5228f, 2f, 12f)
                curveTo(2f, 6.47715f, 6.47715f, 2f, 12f, 2f)
                close()
                moveTo(12f, 5f)
                curveTo(8.13401f, 5f, 5f, 8.13401f, 5f, 12f)
                curveTo(5f, 15.866f, 8.13401f, 19f, 12f, 19f)
                curveTo(15.866f, 19f, 19f, 15.866f, 19f, 12f)
                curveTo(19f, 8.13401f, 15.866f, 5f, 12f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 5f)
                curveTo(8.13401f, 5f, 5f, 8.13401f, 5f, 12f)
                curveTo(5f, 15.866f, 8.13401f, 19f, 12f, 19f)
                curveTo(15.866f, 19f, 19f, 15.866f, 19f, 12f)
                curveTo(19f, 8.13401f, 15.866f, 5f, 12f, 5f)
                close()
                moveTo(12f, 8.96387f)
                curveTo(12f, 7.87953f, 11.0887f, 6.96607f, 10.0869f, 7.38086f)
                curveTo(9.48029f, 7.63213f, 8.92914f, 8.00055f, 8.46484f, 8.46484f)
                curveTo(8.00055f, 8.92914f, 7.63213f, 9.48029f, 7.38086f, 10.0869f)
                curveTo(7.12964f, 10.6935f, 7f, 11.3435f, 7f, 12f)
                curveTo(7f, 12.6565f, 7.12964f, 13.3065f, 7.38086f, 13.9131f)
                curveTo(7.63213f, 14.5197f, 8.00055f, 15.0709f, 8.46484f, 15.5352f)
                curveTo(8.92914f, 15.9994f, 9.48029f, 16.3679f, 10.0869f, 16.6191f)
                curveTo(11.0887f, 17.0339f, 12f, 16.1205f, 12f, 15.0361f)
                verticalLineTo(8.96387f)
                close()
            }
        }.also { _colortheme = it }

    /** `compass.svg` */
    val Compass: ImageVector
        get() = _compass ?: icon("Compass") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.1567f, 10.7095f)
                curveTo(10.4154f, 10.34f, 12.7801f, 8.78812f, 14.2573f, 7.83889f)
                curveTo(14.7016f, 7.55335f, 15.2618f, 7.94148f, 15.149f, 8.45748f)
                curveTo(14.78f, 10.1456f, 14.1556f, 12.8439f, 13.8429f, 13.2906f)
                curveTo(13.5301f, 13.7372f, 11.2081f, 15.2468f, 9.74798f, 16.1709f)
                curveTo(9.30168f, 16.4534f, 8.74537f, 16.0598f, 8.86171f, 15.5446f)
                curveTo(9.24847f, 13.8318f, 9.89797f, 11.0789f, 10.1567f, 10.7095f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.75f, 12f)
                curveTo(18.75f, 8.27208f, 15.7279f, 5.25f, 12f, 5.25f)
                curveTo(8.27208f, 5.25f, 5.25f, 8.27208f, 5.25f, 12f)
                curveTo(5.25f, 15.7279f, 8.27208f, 18.75f, 12f, 18.75f)
                verticalLineTo(21f)
                curveTo(7.02944f, 21f, 3f, 16.9706f, 3f, 12f)
                curveTo(3f, 7.02944f, 7.02944f, 3f, 12f, 3f)
                curveTo(16.9706f, 3f, 21f, 7.02944f, 21f, 12f)
                curveTo(21f, 16.9706f, 16.9706f, 21f, 12f, 21f)
                verticalLineTo(18.75f)
                curveTo(15.7279f, 18.75f, 18.75f, 15.7279f, 18.75f, 12f)
                close()
            }
        }.also { _compass = it }

    /** `copy.svg` */
    val Copy: ImageVector
        get() = _copy ?: icon("Copy") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.506f, 15.363f)
                curveTo(6.499f, 14.476f, 6.509f, 13.592f, 6.57f, 12.707f)
                curveTo(6.7f, 10.82f, 7.124f, 9.336f, 8.599f, 8.048f)
                curveTo(8.946f, 7.745f, 9.333f, 7.486f, 9.742f, 7.274f)
                curveTo(10.226f, 7.024f, 10.746f, 6.84f, 11.28f, 6.73f)
                curveTo(12.505f, 6.478f, 14.102f, 6.494f, 15.363f, 6.506f)
                curveTo(15.176f, 5.042f, 14.204f, 3.789f, 12.794f, 3.317f)
                curveTo(12.061f, 3.072f, 11.247f, 3.054f, 10.48f, 3.027f)
                curveTo(9.594f, 2.996f, 8.709f, 2.996f, 7.823f, 3.036f)
                curveTo(6.201f, 3.109f, 4.824f, 3.286f, 3.811f, 4.724f)
                curveTo(3.038f, 5.822f, 3.042f, 7.219f, 3.01f, 8.509f)
                curveTo(2.992f, 9.244f, 3.003f, 9.98f, 3.037f, 10.714f)
                curveTo(3.063f, 11.258f, 3.081f, 11.821f, 3.196f, 12.354f)
                curveTo(3.446f, 13.514f, 4.214f, 14.512f, 5.292f, 15.017f)
                curveTo(5.676f, 15.197f, 6.086f, 15.309f, 6.506f, 15.363f)
                close()
                moveTo(13.428f, 8.529f)
                curveTo(12.614f, 8.565f, 11.761f, 8.587f, 10.996f, 8.894f)
                curveTo(9.818f, 9.366f, 8.962f, 10.408f, 8.696f, 11.645f)
                curveTo(8.563f, 12.263f, 8.554f, 12.917f, 8.526f, 13.547f)
                curveTo(8.487f, 14.411f, 8.486f, 15.283f, 8.534f, 16.148f)
                curveTo(8.579f, 16.941f, 8.594f, 17.757f, 8.894f, 18.504f)
                curveTo(9.368f, 19.682f, 10.407f, 20.537f, 11.645f, 20.803f)
                curveTo(12.225f, 20.928f, 12.84f, 20.944f, 13.431f, 20.97f)
                curveTo(14.31f, 21.009f, 15.19f, 21.009f, 16.068f, 20.97f)
                curveTo(16.809f, 20.937f, 17.586f, 20.92f, 18.294f, 20.683f)
                curveTo(19.573f, 20.255f, 20.521f, 19.168f, 20.804f, 17.854f)
                curveTo(20.929f, 17.275f, 20.944f, 16.659f, 20.97f, 16.068f)
                curveTo(21.006f, 15.264f, 21.009f, 14.459f, 20.98f, 13.655f)
                curveTo(20.951f, 12.846f, 20.943f, 11.979f, 20.683f, 11.206f)
                curveTo(20.254f, 9.927f, 19.169f, 8.979f, 17.854f, 8.696f)
                curveTo(17.342f, 8.586f, 16.806f, 8.571f, 16.285f, 8.541f)
                curveTo(15.335f, 8.487f, 14.379f, 8.486f, 13.428f, 8.529f)
                close()
            }
        }.also { _copy = it }

    /** `cross-circle.svg` */
    val CrossCircle: ImageVector
        get() = _crosscircle ?: icon("CrossCircle") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(20.923f, 10.825f)
                curveTo(20.277f, 5.929f, 15.722f, 2.431f, 10.825f, 3.077f)
                curveTo(5.929f, 3.723f, 2.431f, 8.278f, 3.077f, 13.175f)
                curveTo(3.723f, 18.071f, 8.278f, 21.569f, 13.175f, 20.923f)
                curveTo(18.071f, 20.277f, 21.569f, 15.722f, 20.923f, 10.825f)
                close()
                moveTo(13.277f, 12f)
                lineTo(15.061f, 13.585f)
                curveTo(15.36f, 13.85f, 15.86f, 14.193f, 16.029f, 14.559f)
                curveTo(16.434f, 15.433f, 15.485f, 16.343f, 14.625f, 16.056f)
                curveTo(14.249f, 15.931f, 13.993f, 15.521f, 13.743f, 15.24f)
                lineTo(12f, 13.277f)
                lineTo(10.415f, 15.061f)
                curveTo(10.15f, 15.36f, 9.807f, 15.86f, 9.441f, 16.029f)
                curveTo(8.567f, 16.434f, 7.657f, 15.485f, 7.944f, 14.625f)
                curveTo(8.069f, 14.249f, 8.479f, 13.993f, 8.76f, 13.743f)
                lineTo(10.723f, 12f)
                lineTo(8.939f, 10.415f)
                curveTo(8.64f, 10.15f, 8.14f, 9.807f, 7.971f, 9.441f)
                curveTo(7.566f, 8.567f, 8.515f, 7.657f, 9.375f, 7.944f)
                curveTo(9.751f, 8.069f, 10.007f, 8.479f, 10.257f, 8.76f)
                lineTo(12f, 10.723f)
                lineTo(13.584f, 8.94f)
                curveTo(13.894f, 8.592f, 14.184f, 8.129f, 14.628f, 7.943f)
                curveTo(15.52f, 7.569f, 16.45f, 8.68f, 15.996f, 9.504f)
                curveTo(15.812f, 9.837f, 15.363f, 10.145f, 15.078f, 10.399f)
                lineTo(13.277f, 12f)
                close()
            }
        }.also { _crosscircle = it }

    /** `cross.svg` */
    val Cross: ImageVector
        get() = _cross ?: icon("Cross") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.958f, 3.95801f)
                curveTo(18.4881f, 3.95763f, 19.0166f, 4.18846f, 19.4141f, 4.58594f)
                curveTo(19.8115f, 4.98342f, 20.0424f, 5.51194f, 20.042f, 6.04199f)
                curveTo(20.0423f, 6.57267f, 19.8115f, 7.06147f, 19.4141f, 7.41406f)
                curveTo(19.3082f, 7.50811f, 19.2025f, 7.60225f, 19.0967f, 7.69629f)
                curveTo(17.4824f, 9.13092f, 15.8673f, 10.5653f, 14.2529f, 12f)
                curveTo(15.8673f, 13.4347f, 17.4824f, 14.8691f, 19.0967f, 16.3037f)
                curveTo(19.2025f, 16.3978f, 19.3082f, 16.4919f, 19.4141f, 16.5859f)
                curveTo(19.8115f, 16.9385f, 20.0423f, 17.4273f, 20.042f, 17.958f)
                curveTo(20.0424f, 18.4881f, 19.8115f, 19.0166f, 19.4141f, 19.4141f)
                curveTo(19.0166f, 19.8115f, 18.4881f, 20.0424f, 17.958f, 20.042f)
                curveTo(17.4273f, 20.0423f, 16.9385f, 19.8115f, 16.5859f, 19.4141f)
                curveTo(16.4919f, 19.3082f, 16.3978f, 19.2025f, 16.3037f, 19.0967f)
                curveTo(14.8691f, 17.4824f, 13.4347f, 15.8673f, 12f, 14.2529f)
                curveTo(10.5653f, 15.8673f, 9.13092f, 17.4824f, 7.69629f, 19.0967f)
                curveTo(7.60225f, 19.2025f, 7.50811f, 19.3082f, 7.41406f, 19.4141f)
                curveTo(7.06147f, 19.8115f, 6.57267f, 20.0423f, 6.04199f, 20.042f)
                curveTo(5.51194f, 20.0424f, 4.98342f, 19.8115f, 4.58594f, 19.4141f)
                curveTo(4.18846f, 19.0166f, 3.95763f, 18.4881f, 3.95801f, 17.958f)
                curveTo(3.95773f, 17.4273f, 4.18854f, 16.9385f, 4.58594f, 16.5859f)
                curveTo(4.69176f, 16.4919f, 4.7975f, 16.3978f, 4.90332f, 16.3037f)
                curveTo(6.51743f, 14.8692f, 8.13186f, 13.4345f, 9.74609f, 12f)
                curveTo(8.13186f, 10.5655f, 6.51743f, 9.13076f, 4.90332f, 7.69629f)
                curveTo(4.7975f, 7.60225f, 4.69176f, 7.50811f, 4.58594f, 7.41406f)
                curveTo(4.18854f, 7.06147f, 3.95773f, 6.57267f, 3.95801f, 6.04199f)
                curveTo(3.95763f, 5.51194f, 4.18846f, 4.98342f, 4.58594f, 4.58594f)
                curveTo(4.98342f, 4.18846f, 5.51194f, 3.95763f, 6.04199f, 3.95801f)
                curveTo(6.57267f, 3.95773f, 7.06147f, 4.18854f, 7.41406f, 4.58594f)
                curveTo(7.50811f, 4.69176f, 7.60225f, 4.7975f, 7.69629f, 4.90332f)
                curveTo(9.13076f, 6.51743f, 10.5655f, 8.13186f, 12f, 9.74609f)
                curveTo(13.4345f, 8.13186f, 14.8692f, 6.51743f, 16.3037f, 4.90332f)
                curveTo(16.3978f, 4.7975f, 16.4919f, 4.69176f, 16.5859f, 4.58594f)
                curveTo(16.9385f, 4.18854f, 17.4273f, 3.95773f, 17.958f, 3.95801f)
                close()
            }
        }.also { _cross = it }

    /** `crown.svg` */
    val Crown: ImageVector
        get() = _crown ?: icon("Crown") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.635f, 18.143f)
                curveToRelative(0.754f, 0f, 1.365f, 0.61f, 1.365f, 1.364f)
                curveToRelative(0f, 0.658f, -0.469f, 1.218f, -1.122f, 1.3f)
                curveToRelative(-1.175f, 0.145f, -3.219f, 0.336f, -5.878f, 0.336f)
                curveToRelative(-2.659f, 0f, -4.704f, -0.19f, -5.879f, -0.337f)
                curveToRelative(-0.652f, -0.08f, -1.12f, -0.64f, -1.12f, -1.299f)
                curveToRelative(0f, -0.753f, 0.61f, -1.364f, 1.364f, -1.364f)
                horizontalLineToRelative(11.27f)
                close()
                moveTo(11.126f, 3.717f)
                arcToRelative(1f, 1f, 0f, false, true, 1.748f, 0f)
                lineToRelative(3.335f, 6.002f)
                arcToRelative(1f, 1f, 0f, false, false, 1.702f, 0.075f)
                lineToRelative(1.551f, -2.295f)
                curveToRelative(0.6f, -0.888f, 1.987f, -0.34f, 1.817f, 0.718f)
                lineToRelative(-1.008f, 6.245f)
                arcToRelative(2f, 2f, 0f, false, true, -1.974f, 1.681f)
                horizontalLineTo(5.703f)
                arcToRelative(2f, 2f, 0f, false, true, -1.974f, -1.681f)
                lineTo(2.722f, 8.217f)
                curveTo(2.552f, 7.16f, 3.938f, 6.611f, 4.537f, 7.5f)
                lineToRelative(1.551f, 2.295f)
                arcToRelative(1f, 1f, 0f, false, false, 1.703f, -0.075f)
                lineToRelative(3.335f, -6.002f)
                close()
            }
        }.also { _crown = it }

    /** `cutlery.svg` */
    val Cutlery: ImageVector
        get() = _cutlery ?: icon("Cutlery") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.625f, 11.4706f)
                lineTo(9.48621f, 18.7655f)
                curveTo(9.6266f, 19.9548f, 8.69751f, 21f, 7.5f, 21f)
                curveTo(6.30249f, 21f, 5.3734f, 19.9548f, 5.51379f, 18.7655f)
                lineTo(6.375f, 11.4706f)
                curveTo(6.02675f, 11.4706f, 5.85262f, 11.4706f, 5.70595f, 11.4561f)
                curveTo(4.28162f, 11.3159f, 3.15473f, 10.189f, 3.01445f, 8.76464f)
                curveTo(3f, 8.61797f, 3f, 8.44384f, 3f, 8.09559f)
                verticalLineTo(4.125f)
                curveTo(3f, 3.50368f, 3.50368f, 3f, 4.125f, 3f)
                curveTo(4.74632f, 3f, 5.25f, 3.50368f, 5.25f, 4.125f)
                verticalLineTo(7.73162f)
                curveTo(5.25f, 8.04228f, 5.50184f, 8.29412f, 5.8125f, 8.29412f)
                curveTo(6.12316f, 8.29412f, 6.375f, 8.04228f, 6.375f, 7.73162f)
                verticalLineTo(4.125f)
                curveTo(6.375f, 3.50368f, 6.87868f, 3f, 7.5f, 3f)
                curveTo(8.12132f, 3f, 8.625f, 3.50368f, 8.625f, 4.125f)
                verticalLineTo(7.73162f)
                curveTo(8.625f, 8.04228f, 8.87684f, 8.29412f, 9.1875f, 8.29412f)
                curveTo(9.49816f, 8.29412f, 9.75f, 8.04228f, 9.75f, 7.73162f)
                verticalLineTo(4.125f)
                curveTo(9.75f, 3.50368f, 10.2537f, 3f, 10.875f, 3f)
                curveTo(11.4963f, 3f, 12f, 3.50368f, 12f, 4.125f)
                verticalLineTo(8.09559f)
                curveTo(12f, 8.44384f, 12f, 8.61797f, 11.9856f, 8.76464f)
                curveTo(11.8453f, 10.189f, 10.7184f, 11.3159f, 9.29405f, 11.4561f)
                curveTo(9.14738f, 11.4706f, 8.97325f, 11.4706f, 8.625f, 11.4706f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20f, 18.9036f)
                curveTo(20f, 18.9931f, 20f, 19.0378f, 19.9986f, 19.0757f)
                curveTo(19.959f, 20.1208f, 19.1208f, 20.959f, 18.0757f, 20.9986f)
                curveTo(18.0378f, 21f, 17.9931f, 21f, 17.9036f, 21f)
                curveTo(17.7915f, 21f, 17.7354f, 21f, 17.6916f, 20.9981f)
                curveTo(16.4579f, 20.9439f, 15.5676f, 19.7957f, 15.8224f, 18.5874f)
                curveTo(15.8314f, 18.5444f, 15.8454f, 18.4901f, 15.8733f, 18.3815f)
                lineTo(17f, 14f)
                curveTo(17f, 14f, 14f, 12.8143f, 14f, 8.65714f)
                curveTo(14f, 6.29124f, 15.9434f, 4.78597f, 17.6181f, 3.92804f)
                curveTo(18.5681f, 3.44135f, 19.0431f, 3.19801f, 19.5216f, 3.49048f)
                curveTo(20f, 3.78294f, 20f, 4.37581f, 20f, 5.56155f)
                verticalLineTo(18.9036f)
                close()
            }
        }.also { _cutlery = it }

    /** `dot-list.svg` */
    val DotList: ImageVector
        get() = _dotlist ?: icon("DotList") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.75f, 7f)
                curveTo(16.1933f, 7f, 17.6075f, 6.96127f, 18.5239f, 6.92954f)
                curveTo(19.2007f, 6.9061f, 20.0001f, 6.67725f, 20.0001f, 6f)
                curveTo(20.0001f, 5.32275f, 19.2007f, 5.0939f, 18.5239f, 5.07046f)
                curveTo(17.6075f, 5.03873f, 16.1933f, 5f, 14.75f, 5f)
                curveTo(13.3575f, 5f, 12.0733f, 5.03605f, 11.2258f, 5.06709f)
                curveTo(10.5487f, 5.09188f, 9.75f, 5.3225f, 9.75f, 6f)
                curveTo(9.75f, 6.6775f, 10.5487f, 6.90812f, 11.2258f, 6.93291f)
                curveTo(12.0733f, 6.96395f, 13.3575f, 7f, 14.75f, 7f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14f, 13f)
                curveTo(15.2693f, 13f, 16.3138f, 12.97f, 17.0249f, 12.9412f)
                curveTo(17.7025f, 12.9138f, 18.5001f, 12.6782f, 18.5001f, 12f)
                curveTo(18.5001f, 11.3218f, 17.7025f, 11.0862f, 17.0249f, 11.0588f)
                curveTo(16.3138f, 11.03f, 15.2693f, 11f, 14f, 11f)
                curveTo(12.8055f, 11f, 11.8696f, 11.0265f, 11.2249f, 11.0537f)
                curveTo(10.5468f, 11.0822f, 9.75f, 11.3213f, 9.75f, 12f)
                curveTo(9.75f, 12.6787f, 10.5468f, 12.9178f, 11.2249f, 12.9463f)
                curveTo(11.8696f, 12.9735f, 12.8055f, 13f, 14f, 13f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.25f, 19f)
                curveTo(14.2638f, 19f, 15.0053f, 18.9809f, 15.5259f, 18.9585f)
                curveTo(16.2059f, 18.9293f, 17.0001f, 18.6806f, 17.0001f, 18f)
                curveTo(17.0001f, 17.3194f, 16.2059f, 17.0707f, 15.5259f, 17.0415f)
                curveTo(15.0053f, 17.0191f, 14.2638f, 17f, 13.25f, 17f)
                curveTo(12.343f, 17f, 11.6883f, 17.0153f, 11.2237f, 17.0345f)
                curveTo(10.5419f, 17.0628f, 9.75f, 17.3176f, 9.75f, 18f)
                curveTo(9.75f, 18.6824f, 10.5419f, 18.9372f, 11.2237f, 18.9655f)
                curveTo(11.6883f, 18.9847f, 12.343f, 19f, 13.25f, 19f)
                close()
            }
        }.also { _dotlist = it }

    /** `dots-horizontal.svg` */
    val DotsHorizontal: ImageVector
        get() = _dotshorizontal ?: icon("DotsHorizontal") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.962f, 11.61f)
                curveTo(7.75f, 10.541f, 6.678f, 9.826f, 5.61f, 10.038f)
                curveTo(4.541f, 10.25f, 3.826f, 11.322f, 4.038f, 12.39f)
                curveTo(4.25f, 13.459f, 5.322f, 14.174f, 6.39f, 13.962f)
                curveTo(7.459f, 13.75f, 8.174f, 12.678f, 7.962f, 11.61f)
                close()
                moveTo(13.848f, 11.235f)
                curveTo(13.432f, 10.227f, 12.242f, 9.736f, 11.235f, 10.152f)
                curveTo(10.227f, 10.568f, 9.736f, 11.758f, 10.152f, 12.765f)
                curveTo(10.568f, 13.773f, 11.758f, 14.264f, 12.765f, 13.848f)
                curveTo(13.773f, 13.432f, 14.264f, 12.242f, 13.848f, 11.235f)
                close()
                moveTo(19.848f, 11.235f)
                curveTo(19.432f, 10.227f, 18.242f, 9.736f, 17.235f, 10.152f)
                curveTo(16.227f, 10.568f, 15.736f, 11.758f, 16.152f, 12.765f)
                curveTo(16.568f, 13.773f, 17.758f, 14.264f, 18.765f, 13.848f)
                curveTo(19.773f, 13.432f, 20.264f, 12.242f, 19.848f, 11.235f)
                close()
            }
        }.also { _dotshorizontal = it }

    /** `dots-vertical.svg` */
    val DotsVertical: ImageVector
        get() = _dotsvertical ?: icon("DotsVertical") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.39f, 7.962f)
                curveTo(13.459f, 7.75f, 14.174f, 6.678f, 13.962f, 5.61f)
                curveTo(13.75f, 4.541f, 12.678f, 3.826f, 11.61f, 4.038f)
                curveTo(10.541f, 4.25f, 9.826f, 5.322f, 10.038f, 6.39f)
                curveTo(10.25f, 7.459f, 11.322f, 8.174f, 12.39f, 7.962f)
                close()
                moveTo(12.765f, 13.848f)
                curveTo(13.773f, 13.432f, 14.264f, 12.242f, 13.848f, 11.235f)
                curveTo(13.432f, 10.227f, 12.242f, 9.736f, 11.235f, 10.152f)
                curveTo(10.227f, 10.568f, 9.736f, 11.758f, 10.152f, 12.765f)
                curveTo(10.568f, 13.773f, 11.758f, 14.264f, 12.765f, 13.848f)
                close()
                moveTo(12.765f, 19.848f)
                curveTo(13.773f, 19.432f, 14.264f, 18.242f, 13.848f, 17.235f)
                curveTo(13.432f, 16.227f, 12.242f, 15.736f, 11.235f, 16.152f)
                curveTo(10.227f, 16.568f, 9.736f, 17.758f, 10.152f, 18.765f)
                curveTo(10.568f, 19.773f, 11.758f, 20.264f, 12.765f, 19.848f)
                close()
            }
        }.also { _dotsvertical = it }

    /** `download.svg` */
    val Download: ImageVector
        get() = _download ?: icon("Download") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.483f, 10.896f)
                lineTo(13.711f, 6.237f)
                curveTo(13.745f, 5.544f, 13.905f, 4.567f, 13.626f, 3.928f)
                curveTo(12.999f, 2.496f, 10.808f, 2.528f, 10.162f, 3.928f)
                curveTo(9.881f, 4.537f, 10.044f, 5.577f, 10.076f, 6.239f)
                lineTo(10.294f, 10.673f)
                lineTo(8.773f, 9.152f)
                curveTo(8.369f, 8.748f, 7.997f, 8.252f, 7.427f, 8.088f)
                curveTo(6.381f, 7.787f, 5.333f, 8.773f, 5.566f, 9.833f)
                curveTo(5.716f, 10.514f, 6.362f, 10.983f, 6.833f, 11.454f)
                lineTo(10.09f, 14.712f)
                curveTo(10.627f, 15.249f, 11.151f, 16f, 11.99f, 16f)
                curveTo(12.7f, 16f, 13.109f, 15.513f, 13.574f, 15.048f)
                lineTo(15.83f, 12.789f)
                lineTo(17.566f, 11.051f)
                curveTo(18.082f, 10.535f, 18.558f, 10.137f, 18.45f, 9.334f)
                curveTo(18.322f, 8.383f, 17.302f, 7.79f, 16.41f, 8.142f)
                curveTo(15.959f, 8.32f, 15.641f, 8.742f, 15.307f, 9.075f)
                lineTo(13.483f, 10.896f)
                close()
                moveTo(18.888f, 20.949f)
                curveTo(20.184f, 20.645f, 20.375f, 18.849f, 19.25f, 18.201f)
                curveTo(18.794f, 17.938f, 18.264f, 18f, 17.759f, 18f)
                lineTo(15.287f, 18.001f)
                lineTo(8.368f, 18.002f)
                lineTo(6.391f, 18.003f)
                curveTo(5.976f, 18.003f, 5.517f, 17.943f, 5.112f, 18.051f)
                curveTo(3.858f, 18.386f, 3.577f, 20.169f, 4.75f, 20.799f)
                curveTo(5.218f, 21.05f, 5.725f, 21f, 6.241f, 21f)
                lineTo(8.713f, 20.999f)
                lineTo(15.632f, 20.998f)
                curveTo(16.282f, 20.998f, 18.4f, 21.063f, 18.888f, 20.949f)
                close()
            }
        }.also { _download = it }

    /** `ecoledirecte.svg` */
    val Ecoledirecte: ImageVector
        get() = _ecoledirecte ?: icon("Ecoledirecte", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.987f, 11.521f)
                curveTo(20.7444f, 8.27411f, 16.5253f, 5.92916f, 11.5774f, 6.3305f)
                curveTo(6.62954f, 6.73185f, 2.78561f, 10.3287f, 3.00929f, 13.5764f)
                curveTo(3.00929f, 13.5764f, 4.84287f, 7.96566f, 11.0281f, 7.47954f)
                curveTo(14.9821f, 7.17108f, 18.3615f, 9.0272f, 18.5825f, 11.6545f)
                curveTo(18.7629f, 13.8416f, 16.638f, 15.8032f, 13.6346f, 16.6465f)
                curveTo(13.0601f, 16.8016f, 13.1927f, 16.5807f, 13.2369f, 16.3814f)
                curveTo(13.2811f, 16.182f, 13.126f, 16.1171f, 12.9943f, 16.1171f)
                curveTo(12.9943f, 16.1171f, 11.9337f, 16.2497f, 11.2266f, 16.2497f)
                curveTo(10.7159f, 16.2488f, 10.2063f, 16.2045f, 9.70324f, 16.1171f)
                curveTo(9.63583f, 16.1198f, 9.5701f, 16.0957f, 9.52041f, 16.05f)
                curveTo(9.47072f, 16.0044f, 9.44113f, 15.941f, 9.43808f, 15.8736f)
                curveTo(9.43721f, 15.8664f, 9.43721f, 15.8591f, 9.43808f, 15.8519f)
                verticalLineTo(15.8077f)
                lineTo(9.72489f, 14.1067f)
                verticalLineTo(14.0626f)
                horizontalLineTo(11.9499f)
                curveTo(12.1105f, 14.0581f, 12.2629f, 13.9907f, 12.3744f, 13.875f)
                curveTo(12.4859f, 13.7593f, 12.5475f, 13.6045f, 12.546f, 13.4438f)
                curveTo(12.5431f, 13.2845f, 12.48f, 13.1322f, 12.3694f, 13.0174f)
                curveTo(12.2589f, 12.9027f, 12.109f, 12.834f, 11.9499f, 12.8251f)
                horizontalLineTo(9.89895f)
                verticalLineTo(12.8053f)
                lineTo(10.2083f, 11.171f)
                curveTo(10.2313f, 11.0913f, 10.2686f, 11.0165f, 10.3183f, 10.9501f)
                curveTo(10.3409f, 10.9284f, 10.3625f, 10.9284f, 10.3851f, 10.9059f)
                curveTo(10.4067f, 10.9059f, 10.4067f, 10.9059f, 10.4067f, 10.8842f)
                curveTo(10.6719f, 10.7517f, 11.3564f, 10.6633f, 12.1736f, 10.6633f)
                curveTo(12.7316f, 10.6455f, 13.2893f, 10.7062f, 13.8304f, 10.8436f)
                curveTo(13.9502f, 10.8289f, 14.0621f, 10.7759f, 14.1495f, 10.6926f)
                curveTo(14.2369f, 10.6093f, 14.2952f, 10.5f, 14.3156f, 10.381f)
                lineTo(14.4698f, 9.56384f)
                curveTo(14.4821f, 9.46824f, 14.4629f, 9.37125f, 14.4153f, 9.28747f)
                curveTo(14.3676f, 9.2037f, 14.294f, 9.13768f, 14.2056f, 9.09936f)
                curveTo(13.7636f, 8.92349f, 12.7688f, 8.79001f, 11.599f, 8.79001f)
                curveTo(10.1849f, 8.79001f, 9.01328f, 8.98933f, 8.79321f, 9.23194f)
                curveTo(8.69962f, 9.3208f, 8.63648f, 9.43696f, 8.61283f, 9.56384f)
                lineTo(8.52264f, 10.4252f)
                lineTo(8.01487f, 12.9649f)
                curveTo(7.61713f, 15.1295f, 7.15355f, 17.4276f, 7.41871f, 17.5376f)
                curveTo(9.04445f, 18.0637f, 10.758f, 18.2639f, 12.4613f, 18.1265f)
                curveTo(17.4308f, 17.7279f, 21.2522f, 14.7687f, 20.987f, 11.521f)
                close()
            }
        }.also { _ecoledirecte = it }

    /** `emoji.svg` */
    val Emoji: ImageVector
        get() = _emoji ?: icon("Emoji", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.4248f, 2.85913f)
                curveTo(17.8979f, 2.90605f, 21.9511f, 6.95927f, 21.998f, 12.4324f)
                curveTo(21.9992f, 12.5721f, 22f, 12.7138f, 22f, 12.8572f)
                curveTo(22f, 13.0005f, 21.9992f, 13.1423f, 21.998f, 13.282f)
                curveTo(21.9511f, 18.7551f, 17.8979f, 22.8083f, 12.4248f, 22.8552f)
                curveTo(12.2851f, 22.8564f, 12.1433f, 22.8572f, 12f, 22.8572f)
                curveTo(11.8567f, 22.8572f, 11.7149f, 22.8564f, 11.5752f, 22.8552f)
                curveTo(6.10209f, 22.8083f, 2.04887f, 18.7551f, 2.00195f, 13.282f)
                curveTo(2.00076f, 13.1423f, 2f, 13.0005f, 2f, 12.8572f)
                curveTo(2f, 12.7138f, 2.00076f, 12.5721f, 2.00195f, 12.4324f)
                curveTo(2.04887f, 6.95927f, 6.10209f, 2.90605f, 11.5752f, 2.85913f)
                curveTo(11.7149f, 2.85794f, 11.8567f, 2.85718f, 12f, 2.85718f)
                curveTo(12.1433f, 2.85718f, 12.2851f, 2.85794f, 12.4248f, 2.85913f)
                close()
                moveTo(9f, 13.8572f)
                curveTo(8.44788f, 13.8574f, 8f, 14.305f, 8f, 14.8572f)
                verticalLineTo(16.3083f)
                curveTo(8f, 17.6622f, 9.7914f, 18.7601f, 12f, 18.7605f)
                curveTo(14.2087f, 18.7602f, 16f, 17.6623f, 16f, 16.3083f)
                verticalLineTo(14.8572f)
                curveTo(16f, 14.3049f, 15.5523f, 13.8572f, 15f, 13.8572f)
                horizontalLineTo(9f)
                close()
                moveTo(8f, 7.85718f)
                curveTo(6.87408f, 7.85718f, 6.07426f, 8.34903f, 5.58887f, 9.02319f)
                curveTo(5.14019f, 9.64636f, 5f, 10.3638f, 5f, 10.8572f)
                curveTo(5f, 11.4095f, 5.44772f, 11.8572f, 6f, 11.8572f)
                curveTo(6.55228f, 11.8572f, 7f, 11.4095f, 7f, 10.8572f)
                curveTo(7f, 10.6839f, 7.0606f, 10.4013f, 7.21191f, 10.1912f)
                curveTo(7.32656f, 10.0321f, 7.52631f, 9.85718f, 8f, 9.85718f)
                curveTo(8.47369f, 9.85718f, 8.67344f, 10.0321f, 8.78809f, 10.1912f)
                curveTo(8.9394f, 10.4013f, 9f, 10.6839f, 9f, 10.8572f)
                curveTo(9f, 11.4095f, 9.44772f, 11.8572f, 10f, 11.8572f)
                curveTo(10.5523f, 11.8572f, 11f, 11.4095f, 11f, 10.8572f)
                curveTo(11f, 10.3638f, 10.8598f, 9.64636f, 10.4111f, 9.02319f)
                curveTo(9.92574f, 8.34903f, 9.12592f, 7.85718f, 8f, 7.85718f)
                close()
                moveTo(16f, 7.85718f)
                curveTo(14.8741f, 7.85718f, 14.0743f, 8.34903f, 13.5889f, 9.02319f)
                curveTo(13.1402f, 9.64636f, 13f, 10.3638f, 13f, 10.8572f)
                curveTo(13f, 11.4095f, 13.4477f, 11.8572f, 14f, 11.8572f)
                curveTo(14.5523f, 11.8572f, 15f, 11.4095f, 15f, 10.8572f)
                curveTo(15f, 10.6839f, 15.0606f, 10.4013f, 15.2119f, 10.1912f)
                curveTo(15.3266f, 10.0321f, 15.5263f, 9.85718f, 16f, 9.85718f)
                curveTo(16.4737f, 9.85718f, 16.6734f, 10.0321f, 16.7881f, 10.1912f)
                curveTo(16.9394f, 10.4013f, 17f, 10.6839f, 17f, 10.8572f)
                curveTo(17f, 11.4095f, 17.4477f, 11.8572f, 18f, 11.8572f)
                curveTo(18.5523f, 11.8572f, 19f, 11.4095f, 19f, 10.8572f)
                curveTo(19f, 10.3638f, 18.8598f, 9.64636f, 18.4111f, 9.02319f)
                curveTo(17.9257f, 8.34903f, 17.1259f, 7.85718f, 16f, 7.85718f)
                close()
            }
        }.also { _emoji = it }

    /** `external-link.svg` */
    val ExternalLink: ImageVector
        get() = _externallink ?: icon("ExternalLink") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5279f, 18.5279f, 20.5476f, 15.8049f, 20.8214f)
                curveTo(14.7483f, 20.9276f, 13.4833f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(11.5002f, 7.00012f)
                curveTo(10.9479f, 7.00012f, 10.5002f, 7.44784f, 10.5002f, 8.00012f)
                curveTo(10.5002f, 8.55235f, 10.9479f, 9.00012f, 11.5002f, 9.00012f)
                horizontalLineTo(13.5861f)
                lineTo(6.79315f, 15.7931f)
                curveTo(6.40263f, 16.1836f, 6.40263f, 16.8166f, 6.79315f, 17.2072f)
                curveTo(7.18369f, 17.5975f, 7.81674f, 17.5976f, 8.20721f, 17.2072f)
                lineTo(15.0002f, 10.4142f)
                verticalLineTo(13.0001f)
                curveTo(15.0002f, 13.5524f, 15.4479f, 14.0001f, 16.0002f, 14.0001f)
                curveTo(16.5523f, 14f, 17.0001f, 13.5523f, 17.0002f, 13.0001f)
                verticalLineTo(8.00012f)
                curveTo(17.0002f, 7.4479f, 16.5524f, 7.00022f, 16.0002f, 7.00012f)
                horizontalLineTo(11.5002f)
                close()
            }
        }.also { _externallink = it }

    /** `eye-off.svg` */
    val EyeOff: ImageVector
        get() = _eyeoff ?: icon("EyeOff") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.88f, 6.213f)
                curveTo(13.601f, 9.104f, 16.322f, 11.995f, 19.043f, 14.886f)
                curveTo(19.602f, 14.302f, 20.84f, 12.919f, 20.878f, 12.071f)
                curveTo(20.915f, 11.251f, 19.864f, 10.035f, 19.355f, 9.452f)
                curveTo(17.266f, 7.063f, 14.014f, 5.896f, 10.88f, 6.213f)
                close()
                moveTo(18.314f, 20.667f)
                curveTo(19.412f, 21.675f, 21.089f, 20.261f, 20.38f, 18.992f)
                curveTo(20.07f, 18.437f, 19.469f, 17.967f, 19.036f, 17.506f)
                curveTo(17.899f, 16.299f, 16.762f, 15.091f, 15.626f, 13.884f)
                curveTo(13.41f, 11.529f, 11.193f, 9.174f, 8.977f, 6.819f)
                curveTo(7.899f, 5.674f, 6.854f, 4.485f, 5.738f, 3.377f)
                curveTo(4.665f, 2.313f, 2.889f, 3.696f, 3.623f, 5.008f)
                curveTo(3.968f, 5.626f, 4.65f, 6.157f, 5.133f, 6.67f)
                curveTo(6.266f, 7.874f, 7.399f, 9.078f, 8.532f, 10.282f)
                curveTo(10.741f, 12.63f, 12.951f, 14.977f, 15.16f, 17.325f)
                curveTo(16.201f, 18.431f, 17.194f, 19.641f, 18.314f, 20.667f)
                close()
                moveTo(13.122f, 17.787f)
                curveTo(10.401f, 14.896f, 7.68f, 12.005f, 4.959f, 9.114f)
                curveTo(4.353f, 9.759f, 3.228f, 10.997f, 3.127f, 11.917f)
                curveTo(3.041f, 12.692f, 4.124f, 13.938f, 4.579f, 14.46f)
                curveTo(6.691f, 16.889f, 9.929f, 18.121f, 13.122f, 17.787f)
                close()
            }
        }.also { _eyeoff = it }

    /** `eye.svg` */
    val Eye: ImageVector
        get() = _eye ?: icon("Eye") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(2.134f, 12f)
                curveTo(2.134f, 12.7f, 3.111f, 13.962f, 3.548f, 14.494f)
                curveTo(5.583f, 16.973f, 8.529f, 18.374f, 11.722f, 18.49f)
                curveTo(14.973f, 18.608f, 18.28f, 17.125f, 20.352f, 14.617f)
                curveTo(20.782f, 14.096f, 21.795f, 12.784f, 21.86f, 12.118f)
                curveTo(21.935f, 11.352f, 20.834f, 9.967f, 20.352f, 9.383f)
                curveTo(18.369f, 6.983f, 15.364f, 5.622f, 12.278f, 5.51f)
                curveTo(9f, 5.391f, 5.669f, 6.9f, 3.597f, 9.443f)
                curveTo(3.157f, 9.984f, 2.134f, 11.298f, 2.134f, 12f)
                close()
                moveTo(16.347f, 13.165f)
                curveTo(15.705f, 15.547f, 13.221f, 16.99f, 10.835f, 16.347f)
                curveTo(8.453f, 15.705f, 7.01f, 13.221f, 7.653f, 10.835f)
                curveTo(8.295f, 8.453f, 10.779f, 7.01f, 13.165f, 7.653f)
                curveTo(15.547f, 8.295f, 16.99f, 10.779f, 16.347f, 13.165f)
                close()
                moveTo(14.479f, 11.674f)
                curveTo(14.3f, 10.326f, 13.025f, 9.342f, 11.674f, 9.521f)
                curveTo(10.326f, 9.7f, 9.342f, 10.975f, 9.521f, 12.326f)
                curveTo(9.7f, 13.674f, 10.975f, 14.658f, 12.326f, 14.479f)
                curveTo(13.674f, 14.3f, 14.658f, 13.025f, 14.479f, 11.674f)
                close()
            }
        }.also { _eye = it }

    /** `filter.svg` */
    val Filter: ImageVector
        get() = _filter ?: icon("Filter") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(11.7852f, 3f)
                curveTo(14.0362f, 3.00003f, 15.8826f, 3.22356f, 17.3877f, 3.5625f)
                curveTo(21.4464f, 4.47681f, 21.4192f, 8.93176f, 18.4629f, 11.8594f)
                lineTo(18.1182f, 12.2012f)
                curveTo(17.3553f, 12.9566f, 16.4901f, 13.5467f, 15.5684f, 13.9727f)
                curveTo(14.8189f, 14.319f, 14.4438f, 14.4922f, 14.2861f, 14.7383f)
                curveTo(14.1286f, 14.9846f, 14.1289f, 15.3325f, 14.1289f, 16.0273f)
                verticalLineTo(19.4727f)
                curveTo(14.1289f, 20.7662f, 12.5828f, 21.4339f, 11.6416f, 20.5469f)
                curveTo(10.2376f, 19.2228f, 9.44146f, 17.3781f, 9.44142f, 15.4482f)
                curveTo(9.44142f, 15.2567f, 9.44142f, 15.1607f, 9.43068f, 15.0879f)
                curveTo(9.38142f, 14.7552f, 9.22622f, 14.53f, 8.93361f, 14.3643f)
                curveTo(8.86953f, 14.328f, 8.75767f, 14.2845f, 8.53419f, 14.1982f)
                curveTo(7.41307f, 13.7654f, 6.36122f, 13.1003f, 5.45314f, 12.2012f)
                lineTo(5.10841f, 11.8594f)
                curveTo(2.15176f, 8.93166f, 2.12433f, 4.47662f, 6.18361f, 3.5625f)
                curveTo(7.68865f, 3.22363f, 9.53441f, 3.00003f, 11.7852f, 3f)
                close()
                moveTo(11.7852f, 5.20996f)
                curveTo(9.89529f, 5.20996f, 8.36251f, 5.28076f, 7.12697f, 5.38574f)
                curveTo(5.3847f, 5.53378f, 5.40848f, 7.02258f, 7.11036f, 7.42383f)
                curveTo(10.1847f, 8.1486f, 13.3856f, 8.14863f, 16.46f, 7.42383f)
                curveTo(18.1618f, 7.02259f, 18.1855f, 5.53383f, 16.4434f, 5.38574f)
                curveTo(15.2078f, 5.28076f, 13.675f, 5.20996f, 11.7852f, 5.20996f)
                close()
            }
        }.also { _filter = it }

    /** `folder.svg` */
    val Folder: ImageVector
        get() = _folder ?: icon("Folder") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.2951f, 12f)
                curveTo(19.7572f, 12f, 20.4886f, 12.0001f, 20.9132f, 12.373f)
                curveTo(21.1023f, 12.5392f, 21.247f, 12.7507f, 21.3331f, 12.9873f)
                curveTo(21.5261f, 13.5183f, 21.2604f, 14.1996f, 20.7296f, 15.5615f)
                curveTo(20.0195f, 17.3837f, 19.6643f, 18.2954f, 19.005f, 18.915f)
                curveTo(18.7039f, 19.198f, 18.3604f, 19.4325f, 17.9874f, 19.6104f)
                curveTo(17.1707f, 19.9998f, 16.1923f, 20f, 14.2365f, 20f)
                horizontalLineTo(9.83216f)
                curveTo(7.88742f, 20f, 6.91479f, 20.0001f, 6.10462f, 19.6182f)
                curveTo(5.68919f, 19.4222f, 5.31062f, 19.1555f, 4.98548f, 18.8311f)
                curveTo(4.35134f, 18.1983f, 4.02084f, 17.2832f, 3.36146f, 15.4531f)
                curveTo(2.89275f, 14.1522f, 2.65852f, 13.5012f, 2.83997f, 12.9941f)
                curveTo(2.93109f, 12.7397f, 3.0895f, 12.5147f, 3.29798f, 12.3428f)
                curveTo(3.71355f, 12.0002f, 4.40527f, 12f, 5.78822f, 12f)
                horizontalLineTo(18.2951f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.70033f, 4f)
                curveTo(9.18415f, 4f, 9.42625f, 4.00031f, 9.64661f, 4.05078f)
                curveTo(10.0597f, 4.14544f, 10.4322f, 4.36852f, 10.7101f, 4.68848f)
                curveTo(10.8584f, 4.8592f, 10.9725f, 5.07288f, 11.2003f, 5.5f)
                curveTo(11.428f, 5.92693f, 11.5414f, 6.14083f, 11.6896f, 6.31152f)
                curveTo(11.9674f, 6.63143f, 12.3401f, 6.85454f, 12.7531f, 6.94922f)
                curveTo(12.9735f, 6.99971f, 13.2162f, 7f, 13.7003f, 7f)
                horizontalLineTo(17.0001f)
                curveTo(18.6569f, 7.00011f, 20.0001f, 8.34321f, 20.0001f, 10f)
                horizontalLineTo(4.00013f)
                verticalLineTo(8.57129f)
                curveTo(4.00013f, 7.10682f, 4.00001f, 6.37442f, 4.25013f, 5.80078f)
                curveTo(4.55276f, 5.10714f, 5.10631f, 4.55267f, 5.79994f, 4.25f)
                curveTo(6.37366f, 3.99969f, 7.1065f, 4f, 8.57142f, 4f)
                horizontalLineTo(8.70033f)
                close()
            }
        }.also { _folder = it }

    /** `font.svg` */
    val Font: ImageVector
        get() = _font ?: icon("Font") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.30273f, 5.70997f)
                curveTo(9.66489f, 2.41333f, 14.3351f, 2.41333f, 15.6973f, 5.70997f)
                lineTo(17.9873f, 11.252f)
                lineTo(20.8037f, 17.1367f)
                curveTo(21.2806f, 18.133f, 20.8596f, 19.3268f, 19.8633f, 19.8037f)
                curveTo(18.867f, 20.2806f, 17.6732f, 19.8596f, 17.1963f, 18.8633f)
                lineTo(16.3184f, 17.0293f)
                horizontalLineTo(7.68164f)
                lineTo(6.80371f, 18.8633f)
                curveTo(6.32683f, 19.8596f, 5.13303f, 20.2806f, 4.13672f, 19.8037f)
                curveTo(3.14042f, 19.3268f, 2.71944f, 18.133f, 3.19629f, 17.1367f)
                lineTo(6.01172f, 11.252f)
                lineTo(8.30273f, 5.70997f)
                close()
                moveTo(9.69238f, 12.8223f)
                lineTo(9.6709f, 12.8731f)
                lineTo(9.64746f, 12.9219f)
                lineTo(9.5957f, 13.0293f)
                horizontalLineTo(14.4043f)
                lineTo(14.3525f, 12.9219f)
                lineTo(14.3291f, 12.8731f)
                lineTo(14.3076f, 12.8223f)
                lineTo(12f, 7.23731f)
                lineTo(9.69238f, 12.8223f)
                close()
            }
        }.also { _font = it }

    /** `gallery.svg` */
    val Gallery: ImageVector
        get() = _gallery ?: icon("Gallery") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 3f)
                curveTo(13.4831f, 3f, 14.7481f, 3.0725f, 15.8047f, 3.17871f)
                curveTo(18.5277f, 3.45247f, 20.5475f, 5.47227f, 20.8213f, 8.19531f)
                curveTo(20.9275f, 9.25193f, 21f, 10.5169f, 21f, 12f)
                curveTo(21f, 13.4831f, 20.9275f, 14.7481f, 20.8213f, 15.8047f)
                curveTo(20.5475f, 18.5277f, 18.5277f, 20.5475f, 15.8047f, 20.8213f)
                curveTo(14.7481f, 20.9275f, 13.4831f, 21f, 12f, 21f)
                curveTo(10.5169f, 21f, 9.25193f, 20.9275f, 8.19531f, 20.8213f)
                curveTo(5.47227f, 20.5475f, 3.45247f, 18.5277f, 3.17871f, 15.8047f)
                curveTo(3.0725f, 14.7481f, 3f, 13.4831f, 3f, 12f)
                curveTo(3f, 10.5169f, 3.0725f, 9.25193f, 3.17871f, 8.19531f)
                curveTo(3.45247f, 5.47227f, 5.47227f, 3.45247f, 8.19531f, 3.17871f)
                curveTo(9.25193f, 3.0725f, 10.5169f, 3f, 12f, 3f)
                close()
                moveTo(9.8418f, 13.2119f)
                curveTo(9.08036f, 12.5238f, 7.92071f, 12.524f, 7.15918f, 13.2119f)
                lineTo(5.53125f, 14.6826f)
                curveTo(5.27221f, 14.9166f, 5.13402f, 15.2581f, 5.16895f, 15.6055f)
                curveTo(5.34769f, 17.3819f, 6.61813f, 18.6523f, 8.39453f, 18.8311f)
                curveTo(9.38346f, 18.9305f, 10.5822f, 19f, 12f, 19f)
                curveTo(13.4178f, 19f, 14.6165f, 18.9305f, 15.6055f, 18.8311f)
                curveTo(16.8224f, 18.7086f, 17.7998f, 18.0733f, 18.3525f, 17.1143f)
                curveTo(18.7085f, 16.4966f, 18.434f, 15.7477f, 17.9053f, 15.2695f)
                lineTo(17.8418f, 15.2119f)
                curveTo(17.0804f, 14.5238f, 15.9207f, 14.524f, 15.1592f, 15.2119f)
                lineTo(14.9473f, 15.4033f)
                curveTo(14.1857f, 16.091f, 13.0269f, 16.0904f, 12.2656f, 15.4023f)
                lineTo(9.8418f, 13.2119f)
                close()
                moveTo(15f, 7f)
                curveTo(13.8956f, 7.00022f, 13f, 7.89557f, 13f, 9f)
                curveTo(13f, 10.1044f, 13.8956f, 10.9998f, 15f, 11f)
                curveTo(16.1044f, 10.9998f, 17f, 10.1044f, 17f, 9f)
                curveTo(17f, 7.89558f, 16.1044f, 7.00024f, 15f, 7f)
                close()
            }
        }.also { _gallery = it }

    /** `gears.svg` */
    val Gears: ImageVector
        get() = _gears ?: icon("Gears") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(11.9995f, 3f)
                curveTo(12.5927f, 3.00002f, 13.3086f, 3.20228f, 13.8921f, 3.41211f)
                curveTo(14.5527f, 3.64979f, 14.8812f, 4.36002f, 14.7143f, 5.04199f)
                lineTo(14.5307f, 5.78809f)
                curveTo(14.4327f, 6.18858f, 14.6447f, 6.59689f, 15.0014f, 6.80371f)
                curveTo(15.3585f, 7.01063f, 15.8146f, 6.98753f, 16.1128f, 6.70215f)
                lineTo(16.6684f, 6.1709f)
                curveTo(17.1756f, 5.68518f, 17.9554f, 5.61392f, 18.4917f, 6.06738f)
                curveTo(18.9651f, 6.46772f, 19.4979f, 6.98637f, 19.7944f, 7.5f)
                curveTo(20.091f, 8.01372f, 20.2733f, 8.7346f, 20.3833f, 9.34473f)
                curveTo(20.5078f, 10.0358f, 20.0565f, 10.6757f, 19.3823f, 10.8721f)
                lineTo(18.643f, 11.0869f)
                curveTo(18.2471f, 11.2022f, 18.0005f, 11.5876f, 18.0005f, 12f)
                curveTo(18.0005f, 12.4123f, 18.2463f, 12.7975f, 18.6421f, 12.9131f)
                lineTo(19.3833f, 13.1289f)
                curveTo(20.0571f, 13.3255f, 20.5077f, 13.9644f, 20.3833f, 14.6553f)
                curveTo(20.2733f, 15.2654f, 20.0909f, 15.9863f, 19.7944f, 16.5f)
                curveTo(19.4979f, 17.0136f, 18.965f, 17.5323f, 18.4917f, 17.9326f)
                curveTo(17.9555f, 18.386f, 17.1756f, 18.3156f, 16.6684f, 17.8301f)
                lineTo(16.1128f, 17.2979f)
                curveTo(15.8148f, 17.0124f, 15.3587f, 16.9888f, 15.0014f, 17.1953f)
                curveTo(14.6445f, 17.4017f, 14.4325f, 17.8105f, 14.5307f, 18.2109f)
                lineTo(14.7143f, 18.958f)
                curveTo(14.8813f, 19.6401f, 14.5528f, 20.3512f, 13.8921f, 20.5889f)
                curveTo(13.3087f, 20.7987f, 12.5926f, 21f, 11.9995f, 21f)
                curveTo(11.4065f, 20.9999f, 10.6911f, 20.7986f, 10.1079f, 20.5889f)
                curveTo(9.4471f, 20.3512f, 9.11864f, 19.6401f, 9.28562f, 18.958f)
                lineTo(9.46824f, 18.21f)
                curveTo(9.56604f, 17.8097f, 9.3543f, 17.4015f, 8.99754f, 17.1953f)
                curveTo(8.64021f, 16.989f, 8.18412f, 17.0124f, 7.88621f, 17.2979f)
                lineTo(7.33152f, 17.8301f)
                curveTo(6.82436f, 18.3157f, 6.04449f, 18.3859f, 5.50828f, 17.9326f)
                curveTo(5.03495f, 17.5323f, 4.50211f, 17.0136f, 4.20555f, 16.5f)
                curveTo(3.90903f, 15.9863f, 3.7257f, 15.2654f, 3.6157f, 14.6553f)
                curveTo(3.49135f, 13.9644f, 3.94281f, 13.3254f, 4.61668f, 13.1289f)
                lineTo(5.35594f, 12.9131f)
                curveTo(5.7518f, 12.7976f, 6.00041f, 12.4124f, 6.00047f, 12f)
                curveTo(6.00048f, 11.5876f, 5.75186f, 11.2022f, 5.35594f, 11.0869f)
                lineTo(4.61668f, 10.8721f)
                curveTo(3.94264f, 10.6756f, 3.49219f, 10.0357f, 3.61668f, 9.34473f)
                curveTo(3.72668f, 8.73456f, 3.90897f, 8.01373f, 4.20555f, 7.5f)
                curveTo(4.50212f, 6.98632f, 5.03487f, 6.46774f, 5.50828f, 6.06738f)
                curveTo(6.04452f, 5.61392f, 6.82432f, 5.68518f, 7.33152f, 6.1709f)
                lineTo(7.88621f, 6.70215f)
                curveTo(8.18437f, 6.98742f, 8.64039f, 7.01053f, 8.99754f, 6.80371f)
                curveTo(9.35438f, 6.59702f, 9.56625f, 6.18865f, 9.46824f, 5.78809f)
                lineTo(9.28562f, 5.04199f)
                curveTo(9.1187f, 4.35995f, 9.44713f, 3.64975f, 10.1079f, 3.41211f)
                curveTo(10.6912f, 3.20234f, 11.4064f, 3.00008f, 11.9995f, 3f)
                close()
                moveTo(12.0005f, 9f)
                curveTo(10.3436f, 9f, 9.00047f, 10.3431f, 9.00047f, 12f)
                curveTo(9.00047f, 13.6569f, 10.3436f, 15f, 12.0005f, 15f)
                curveTo(13.6571f, 14.9997f, 15.0005f, 13.6567f, 15.0005f, 12f)
                curveTo(15.0005f, 10.3433f, 13.6571f, 9.00026f, 12.0005f, 9f)
                close()
            }
        }.also { _gears = it }

    /** `ghost.svg` */
    val Ghost: ImageVector
        get() = _ghost ?: icon("Ghost", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.85718f)
                curveTo(16.0969f, 3.85718f, 19.7273f, 6.6028f, 20.4102f, 10.6423f)
                curveTo(20.7427f, 12.6102f, 21f, 14.6987f, 21f, 16.449f)
                curveTo(21f, 16.5912f, 20.9991f, 16.7322f, 20.9971f, 16.8718f)
                curveTo(20.9564f, 19.6723f, 20.9359f, 21.0727f, 19.667f, 21.5554f)
                curveTo(18.3977f, 22.038f, 17.3622f, 20.9073f, 15.292f, 18.6453f)
                lineTo(15.0312f, 18.3601f)
                curveTo(13.914f, 20.3864f, 13.3549f, 21.3994f, 12.5674f, 21.6326f)
                curveTo(12.1973f, 21.742f, 11.8027f, 21.742f, 11.4326f, 21.6326f)
                curveTo(10.6451f, 21.3994f, 10.086f, 20.3864f, 8.96875f, 18.3601f)
                lineTo(8.70801f, 18.6453f)
                curveTo(6.63777f, 20.9073f, 5.60232f, 22.038f, 4.33301f, 21.5554f)
                curveTo(3.0641f, 21.0727f, 3.04356f, 19.6723f, 3.00293f, 16.8718f)
                curveTo(3.0009f, 16.7322f, 3f, 16.5912f, 3f, 16.449f)
                curveTo(3f, 14.6987f, 3.25728f, 12.6102f, 3.58984f, 10.6423f)
                curveTo(4.27271f, 6.6028f, 7.90311f, 3.85718f, 12f, 3.85718f)
                close()
                moveTo(8.5f, 9.85718f)
                curveTo(7.11937f, 9.85718f, 6.00013f, 11.0499f, 6f, 12.5212f)
                curveTo(6f, 13.9927f, 7.11929f, 12.8533f, 8.5f, 12.8533f)
                curveTo(9.88071f, 12.8533f, 11f, 13.9927f, 11f, 12.5212f)
                curveTo(10.9999f, 11.0499f, 9.88063f, 9.85718f, 8.5f, 9.85718f)
                close()
                moveTo(15.5f, 9.85718f)
                curveTo(14.1194f, 9.85718f, 13.0001f, 11.0499f, 13f, 12.5212f)
                curveTo(13f, 13.9927f, 14.1193f, 12.8533f, 15.5f, 12.8533f)
                curveTo(16.8807f, 12.8533f, 18f, 13.9927f, 18f, 12.5212f)
                curveTo(17.9999f, 11.0499f, 16.8806f, 9.85718f, 15.5f, 9.85718f)
                close()
            }
        }.also { _ghost = it }

    /** `globe-cross.svg` */
    val GlobeCross: ImageVector
        get() = _globecross ?: icon("GlobeCross") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2f)
                curveTo(17.0827f, 2f, 21.2776f, 5.79198f, 21.9141f, 10.7012f)
                curveTo(21.9619f, 11.07f, 21.5344f, 11.3126f, 21.1846f, 11.1865f)
                curveTo(20.854f, 11.0674f, 20.4977f, 10.9999f, 20.127f, 11f)
                lineTo(20.126f, 11.001f)
                curveTo(20.0205f, 11.001f, 19.9275f, 10.9246f, 19.9121f, 10.8203f)
                curveTo(19.5692f, 8.50077f, 18.2314f, 6.50576f, 16.3457f, 5.2832f)
                curveTo(15.667f, 4.8432f, 14.7905f, 5.02078f, 14.21f, 5.58398f)
                lineTo(12.5176f, 7.22559f)
                curveTo(12.1868f, 7.54639f, 12f, 7.98745f, 12f, 8.44824f)
                curveTo(12f, 9.38888f, 12.7625f, 10.1513f, 13.7031f, 10.1514f)
                horizontalLineTo(15.5762f)
                curveTo(16.6474f, 10.1515f, 17.5529f, 10.8477f, 17.873f, 11.8115f)
                curveTo(17.9017f, 11.8979f, 17.8761f, 11.9918f, 17.8164f, 12.0605f)
                curveTo(17.7945f, 12.0857f, 17.7714f, 12.1119f, 17.748f, 12.1387f)
                curveTo(17.7253f, 12.1648f, 17.7015f, 12.1924f, 17.6777f, 12.2197f)
                curveTo(17.415f, 12.5219f, 16.9454f, 12.5219f, 16.6826f, 12.2197f)
                curveTo(16.6588f, 12.1924f, 16.6351f, 12.1648f, 16.6123f, 12.1387f)
                lineTo(16.5439f, 12.0605f)
                curveTo(15.9812f, 11.4131f, 15.1562f, 11.0013f, 14.2344f, 11.001f)
                horizontalLineTo(14.2324f)
                curveTo(13.3404f, 11.001f, 12.5322f, 11.3859f, 11.959f, 11.959f)
                curveTo(11.3881f, 12.5304f, 11f, 13.3377f, 11f, 14.2314f)
                curveTo(10.9996f, 15.0981f, 11.364f, 15.8779f, 11.9434f, 16.4355f)
                lineTo(12.0615f, 16.5439f)
                curveTo(12.0865f, 16.5657f, 12.1122f, 16.5883f, 12.1387f, 16.6113f)
                curveTo(12.1648f, 16.6341f, 12.1923f, 16.6578f, 12.2197f, 16.6816f)
                curveTo(12.2991f, 16.7506f, 12.3785f, 16.8196f, 12.458f, 16.8887f)
                curveTo(12.6347f, 17.0422f, 12.6349f, 17.3165f, 12.458f, 17.4697f)
                curveTo(12.3233f, 17.5863f, 12.1278f, 17.5921f, 11.9678f, 17.5137f)
                curveTo(11.7248f, 17.3946f, 11.4519f, 17.3271f, 11.1631f, 17.3271f)
                horizontalLineTo(8.82617f)
                curveTo(8.24987f, 17.3271f, 7.78223f, 16.8595f, 7.78223f, 16.2832f)
                curveTo(7.78238f, 15.707f, 8.24997f, 15.2402f, 8.82617f, 15.2402f)
                horizontalLineTo(8.86914f)
                curveTo(9.46936f, 15.2402f, 9.9559f, 14.7535f, 9.95605f, 14.1533f)
                verticalLineTo(13.6436f)
                curveTo(9.95605f, 12.7619f, 9.24192f, 12.0471f, 8.36035f, 12.0469f)
                horizontalLineTo(8.00195f)
                curveTo(7.16056f, 12.0469f, 6.47852f, 11.3648f, 6.47852f, 10.5234f)
                curveTo(6.47849f, 9.68216f, 5.79632f, 9.00016f, 4.95508f, 9f)
                horizontalLineTo(4.73926f)
                curveTo(4.64071f, 9f, 4.55553f, 9.06706f, 4.52051f, 9.15918f)
                curveTo(4.18484f, 10.0421f, 4f, 10.9994f, 4f, 12f)
                curveTo(4f, 16.0164f, 6.95999f, 19.3395f, 10.8174f, 19.9111f)
                curveTo(10.9228f, 19.9267f, 11f, 20.0194f, 11f, 20.126f)
                curveTo(10.9996f, 20.9373f, 10.4291f, 21.908f, 9.64062f, 21.7178f)
                curveTo(5.25662f, 20.6576f, 2f, 16.7099f, 2f, 12f)
                curveTo(2f, 6.47715f, 6.47715f, 2f, 12f, 2f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.127f, 13f)
                curveTo(20.4383f, 12.9997f, 20.7514f, 13.1371f, 20.9873f, 13.373f)
                curveTo(21.223f, 13.6089f, 21.3606f, 13.9213f, 21.3604f, 14.2324f)
                curveTo(21.3605f, 14.544f, 21.223f, 14.8295f, 20.9873f, 15.0342f)
                curveTo(20.9344f, 15.0802f, 20.881f, 15.1268f, 20.8281f, 15.1729f)
                curveTo(20.0586f, 15.842f, 19.2883f, 16.5107f, 18.5186f, 17.1797f)
                curveTo(19.2883f, 17.8487f, 20.0586f, 18.5174f, 20.8281f, 19.1865f)
                curveTo(20.8811f, 19.2326f, 20.9343f, 19.2791f, 20.9873f, 19.3252f)
                curveTo(21.2231f, 19.5299f, 21.3606f, 19.8152f, 21.3604f, 20.127f)
                curveTo(21.3605f, 20.438f, 21.2229f, 20.7506f, 20.9873f, 20.9863f)
                curveTo(20.7514f, 21.2221f, 20.4382f, 21.3596f, 20.127f, 21.3594f)
                curveTo(19.8154f, 21.3595f, 19.5298f, 21.222f, 19.3252f, 20.9863f)
                curveTo(19.2792f, 20.9334f, 19.2325f, 20.8801f, 19.1865f, 20.8271f)
                curveTo(18.5177f, 20.058f, 17.8485f, 19.2888f, 17.1797f, 18.5195f)
                curveTo(16.511f, 19.2886f, 15.8425f, 20.0581f, 15.1738f, 20.8271f)
                curveTo(15.1278f, 20.8801f, 15.0812f, 20.9334f, 15.0352f, 20.9863f)
                curveTo(14.8305f, 21.222f, 14.545f, 21.3595f, 14.2334f, 21.3594f)
                curveTo(13.9222f, 21.3596f, 13.6089f, 21.2221f, 13.373f, 20.9863f)
                curveTo(13.1374f, 20.7506f, 12.9999f, 20.438f, 13f, 20.127f)
                curveTo(12.9997f, 19.8152f, 13.1373f, 19.5299f, 13.373f, 19.3252f)
                curveTo(13.426f, 19.2791f, 13.4792f, 19.2326f, 13.5322f, 19.1865f)
                curveTo(14.3016f, 18.5176f, 15.0713f, 17.8486f, 15.8408f, 17.1797f)
                curveTo(15.0713f, 16.5108f, 14.3016f, 15.8418f, 13.5322f, 15.1729f)
                curveTo(13.4793f, 15.1268f, 13.426f, 15.0802f, 13.373f, 15.0342f)
                curveTo(13.1373f, 14.8295f, 12.9999f, 14.544f, 13f, 14.2324f)
                curveTo(12.9998f, 13.9213f, 13.1374f, 13.6089f, 13.373f, 13.373f)
                curveTo(13.609f, 13.1371f, 13.922f, 12.9997f, 14.2334f, 13f)
                curveTo(14.5451f, 12.9999f, 14.8305f, 13.1372f, 15.0352f, 13.373f)
                curveTo(15.0811f, 13.4259f, 15.1279f, 13.4794f, 15.1738f, 13.5322f)
                curveTo(15.8424f, 14.3011f, 16.5112f, 15.07f, 17.1797f, 15.8389f)
                curveTo(17.8484f, 15.0698f, 18.5178f, 14.3012f, 19.1865f, 13.5322f)
                curveTo(19.2325f, 13.4794f, 19.2793f, 13.4259f, 19.3252f, 13.373f)
                curveTo(19.5298f, 13.1372f, 19.8153f, 12.9999f, 20.127f, 13f)
                close()
            }
        }.also { _globecross = it }

    /** `globe.svg` */
    val Globe: ImageVector
        get() = _globe ?: icon("Globe") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 2f)
                curveTo(17.5228f, 2f, 22f, 6.47715f, 22f, 12f)
                curveTo(22f, 17.5228f, 17.5228f, 22f, 12f, 22f)
                curveTo(6.47715f, 22f, 2f, 17.5228f, 2f, 12f)
                curveTo(2f, 6.47715f, 6.47715f, 2f, 12f, 2f)
                close()
                moveTo(4.73926f, 9f)
                curveTo(4.6407f, 9f, 4.55559f, 9.06709f, 4.52056f, 9.15921f)
                curveTo(4.18489f, 10.0421f, 4f, 10.9994f, 4f, 12f)
                curveTo(4f, 16.4183f, 7.58172f, 20f, 12f, 20f)
                curveTo(12.5088f, 20f, 13f, 19.6719f, 13f, 19.1631f)
                curveTo(12.9998f, 18.149f, 12.1772f, 17.3271f, 11.1631f, 17.3271f)
                horizontalLineTo(8.82617f)
                curveTo(8.24987f, 17.3271f, 7.78223f, 16.8595f, 7.78223f, 16.2832f)
                curveTo(7.78238f, 15.707f, 8.24997f, 15.2402f, 8.82617f, 15.2402f)
                horizontalLineTo(8.86914f)
                curveTo(9.46936f, 15.2402f, 9.9559f, 14.7535f, 9.95605f, 14.1533f)
                verticalLineTo(13.6436f)
                curveTo(9.95605f, 12.7619f, 9.24192f, 12.0471f, 8.36035f, 12.0469f)
                horizontalLineTo(8.00195f)
                curveTo(7.16056f, 12.0469f, 6.47852f, 11.3648f, 6.47852f, 10.5234f)
                curveTo(6.47849f, 9.68216f, 5.79632f, 9.00016f, 4.95508f, 9f)
                horizontalLineTo(4.73926f)
                close()
                moveTo(12.5176f, 7.22559f)
                curveTo(12.1868f, 7.54639f, 12f, 7.98745f, 12f, 8.44824f)
                curveTo(12f, 9.38888f, 12.7625f, 10.1513f, 13.7031f, 10.1514f)
                horizontalLineTo(15.5762f)
                curveTo(16.9149f, 10.1516f, 18f, 11.2374f, 18f, 12.5762f)
                verticalLineTo(13.5f)
                curveTo(18f, 13.7937f, 18.0844f, 14.0672f, 18.2303f, 14.2981f)
                curveTo(18.687f, 15.021f, 19.6577f, 14.4662f, 19.8323f, 13.629f)
                curveTo(19.942f, 13.1032f, 20f, 12.5584f, 20f, 12f)
                curveTo(20f, 9.1841f, 18.5448f, 6.7087f, 16.3457f, 5.28326f)
                curveTo(15.667f, 4.84332f, 14.7905f, 5.02052f, 14.2099f, 5.58373f)
                lineTo(12.5176f, 7.22559f)
                close()
            }
        }.also { _globe = it }

    /** `grades.svg` */
    val Grades: ImageVector
        get() = _grades ?: icon("Grades") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.46423f, 20.0615f)
                curveTo(7.91195f, 21.0181f, 6.68839f, 21.3462f, 5.73181f, 20.7939f)
                curveTo(4.77528f, 20.2416f, 4.44809f, 19.0181f, 5.00037f, 18.0615f)
                lineTo(5.32492f, 17.4997f)
                curveTo(5.50359f, 17.1905f, 5.83364f, 17f, 6.1908f, 17f)
                horizontalLineTo(8.49976f)
                curveTo(9.26956f, 17f, 9.75068f, 17.8333f, 9.36578f, 18.5f)
                lineTo(8.46423f, 20.0615f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.9642f, 18.0615f)
                curveTo(19.5165f, 19.018f, 19.1882f, 20.2416f, 18.2318f, 20.7939f)
                curveTo(17.2752f, 21.3461f, 16.0526f, 21.0181f, 15.5004f, 20.0615f)
                lineTo(14.5988f, 18.5f)
                curveTo(14.2139f, 17.8333f, 14.695f, 17f, 15.4648f, 17f)
                horizontalLineTo(17.7738f)
                curveTo(18.131f, 17f, 18.461f, 17.1905f, 18.6397f, 17.4997f)
                lineTo(18.9642f, 18.0615f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(15.5f, 4f)
                curveTo(17.8456f, 4f, 19.0183f, 4.00018f, 19.8262f, 4.62012f)
                curveTo(20.0342f, 4.77971f, 20.2203f, 4.96584f, 20.3799f, 5.17383f)
                curveTo(20.9998f, 5.98175f, 21f, 7.15442f, 21f, 9.5f)
                curveTo(21f, 11.8456f, 20.9998f, 13.0183f, 20.3799f, 13.8262f)
                curveTo(20.2203f, 14.0342f, 20.0342f, 14.2203f, 19.8262f, 14.3799f)
                curveTo(19.0183f, 14.9998f, 17.8456f, 15f, 15.5f, 15f)
                horizontalLineTo(8.5f)
                curveTo(6.15442f, 15f, 4.98175f, 14.9998f, 4.17383f, 14.3799f)
                curveTo(3.96584f, 14.2203f, 3.77971f, 14.0342f, 3.62012f, 13.8262f)
                curveTo(3.00018f, 13.0183f, 3f, 11.8456f, 3f, 9.5f)
                curveTo(3f, 7.15442f, 3.00018f, 5.98175f, 3.62012f, 5.17383f)
                curveTo(3.77971f, 4.96584f, 3.96584f, 4.77971f, 4.17383f, 4.62012f)
                curveTo(4.98175f, 4.00018f, 6.15442f, 4f, 8.5f, 4f)
                horizontalLineTo(15.5f)
                close()
                moveTo(17.6729f, 6.25977f)
                curveTo(17.2642f, 5.88831f, 16.6313f, 5.91851f, 16.2598f, 6.32715f)
                lineTo(12.4541f, 10.5127f)
                lineTo(10.4668f, 8.32715f)
                curveTo(10.2773f, 8.11893f, 10.009f, 8.00007f, 9.72754f, 8f)
                curveTo(9.44583f, 8f, 9.17682f, 8.11873f, 8.9873f, 8.32715f)
                lineTo(6.25977f, 11.3271f)
                curveTo(5.88831f, 11.7358f, 5.91851f, 12.3687f, 6.32715f, 12.7402f)
                curveTo(6.73581f, 13.1117f, 7.36874f, 13.0815f, 7.74023f, 12.6729f)
                lineTo(9.72656f, 10.4863f)
                lineTo(11.7148f, 12.6729f)
                curveTo(11.9043f, 12.8811f, 12.1726f, 12.9999f, 12.4541f, 13f)
                curveTo(12.7358f, 13f, 13.0048f, 12.8812f, 13.1943f, 12.6729f)
                lineTo(17.7402f, 7.67285f)
                curveTo(18.1117f, 7.26419f, 18.0815f, 6.63126f, 17.6729f, 6.25977f)
                close()
            }
        }.also { _grades = it }

    /** `graduation-hat.svg` */
    val GraduationHat: ImageVector
        get() = _graduationhat ?: icon("GraduationHat", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.4874f, 12.4616f)
                curveTo(16.615f, 12.8784f, 16.8272f, 13.9191f, 16.8272f, 16.2653f)
                curveTo(16.8271f, 17.8289f, 15.4321f, 18.0068f, 13.9346f, 18.82f)
                curveTo(12.8846f, 19.3903f, 12.3592f, 19.6755f, 10.3272f, 19.6755f)
                curveTo(8.29518f, 19.6755f, 7.76985f, 19.3903f, 6.71978f, 18.82f)
                curveTo(5.22225f, 18.0068f, 3.82729f, 17.8289f, 3.8272f, 16.2653f)
                curveTo(3.82721f, 13.9196f, 4.03839f, 12.8786f, 4.16607f, 12.4616f)
                curveTo(6.50512f, 13.872f, 7.86181f, 14.602f, 9.32427f, 14.7868f)
                curveTo(9.99f, 14.8709f, 10.6644f, 14.8709f, 11.3301f, 14.7868f)
                curveTo(12.7924f, 14.602f, 14.1488f, 13.8717f, 16.4874f, 12.4616f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.36919f, 3.69699f)
                curveTo(9.75334f, 3.32912f, 11.2112f, 3.33958f, 12.5899f, 3.72726f)
                curveTo(13.5655f, 4.00164f, 14.4978f, 4.54237f, 16.3614f, 5.62472f)
                lineTo(16.6182f, 5.77414f)
                curveTo(18.0683f, 6.61636f, 18.7938f, 7.03788f, 19.3545f, 7.60422f)
                curveTo(19.9637f, 8.21953f, 20.4324f, 8.95953f, 20.7286f, 9.77316f)
                curveTo(21.0012f, 10.5221f, 21.0725f, 11.3578f, 21.2149f, 13.029f)
                lineTo(21.712f, 18.8591f)
                curveTo(21.7739f, 19.5887f, 21.1982f, 20.2155f, 20.4659f, 20.2155f)
                curveTo(19.7753f, 20.2155f, 19.2149f, 19.6552f, 19.2149f, 18.9646f)
                verticalLineTo(13.4626f)
                curveTo(19.2149f, 12.5952f, 19.2155f, 12.1613f, 19.1231f, 11.8679f)
                curveTo(18.8168f, 10.8959f, 17.8281f, 10.3095f, 16.8282f, 10.5066f)
                curveTo(16.5264f, 10.5661f, 16.1459f, 10.7745f, 15.3848f, 11.1902f)
                curveTo(14.3007f, 11.7822f, 13.7581f, 12.0776f, 13.211f, 12.28f)
                curveTo(11.4513f, 12.9309f, 9.51847f, 12.9427f, 7.75103f, 12.3132f)
                curveTo(7.2016f, 12.1175f, 6.65552f, 11.8285f, 5.5645f, 11.2497f)
                lineTo(4.63384f, 10.7556f)
                curveTo(3.27311f, 10.0337f, 2.59261f, 9.67239f, 2.30864f, 9.22238f)
                curveTo(1.90654f, 8.58503f, 1.89655f, 7.77545f, 2.28325f, 7.12863f)
                curveTo(2.55632f, 6.67193f, 3.2284f, 6.29511f, 4.57134f, 5.54074f)
                curveTo(6.45004f, 4.48542f, 7.38984f, 3.95735f, 8.36919f, 3.69699f)
                close()
            }
        }.also { _graduationhat = it }

    /** `grid.svg` */
    val Grid: ImageVector
        get() = _grid ?: icon("Grid") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7f, 13f)
                curveTo(7.55169f, 13f, 8.03569f, 13.0226f, 8.4541f, 13.0576f)
                curveTo(9.81753f, 13.172f, 10.828f, 14.1825f, 10.9424f, 15.5459f)
                curveTo(10.9774f, 15.9643f, 11f, 16.4483f, 11f, 17f)
                curveTo(11f, 17.5517f, 10.9774f, 18.0357f, 10.9424f, 18.4541f)
                curveTo(10.828f, 19.8175f, 9.81753f, 20.828f, 8.4541f, 20.9424f)
                curveTo(8.03569f, 20.9774f, 7.55169f, 21f, 7f, 21f)
                curveTo(6.44831f, 21f, 5.96431f, 20.9774f, 5.5459f, 20.9424f)
                curveTo(4.18247f, 20.828f, 3.17195f, 19.8175f, 3.05762f, 18.4541f)
                curveTo(3.02256f, 18.0357f, 3f, 17.5517f, 3f, 17f)
                curveTo(3f, 16.4483f, 3.02256f, 15.9643f, 3.05762f, 15.5459f)
                curveTo(3.17195f, 14.1825f, 4.18247f, 13.172f, 5.5459f, 13.0576f)
                curveTo(5.96431f, 13.0226f, 6.44831f, 13f, 7f, 13f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17f, 13f)
                curveTo(17.5517f, 13f, 18.0357f, 13.0226f, 18.4541f, 13.0576f)
                curveTo(19.8175f, 13.172f, 20.828f, 14.1825f, 20.9424f, 15.5459f)
                curveTo(20.9774f, 15.9643f, 21f, 16.4483f, 21f, 17f)
                curveTo(21f, 17.5517f, 20.9774f, 18.0357f, 20.9424f, 18.4541f)
                curveTo(20.828f, 19.8175f, 19.8175f, 20.828f, 18.4541f, 20.9424f)
                curveTo(18.0357f, 20.9774f, 17.5517f, 21f, 17f, 21f)
                curveTo(16.4483f, 21f, 15.9643f, 20.9774f, 15.5459f, 20.9424f)
                curveTo(14.1825f, 20.828f, 13.172f, 19.8175f, 13.0576f, 18.4541f)
                curveTo(13.0226f, 18.0357f, 13f, 17.5517f, 13f, 17f)
                curveTo(13f, 16.4483f, 13.0226f, 15.9643f, 13.0576f, 15.5459f)
                curveTo(13.172f, 14.1825f, 14.1825f, 13.172f, 15.5459f, 13.0576f)
                curveTo(15.9643f, 13.0226f, 16.4483f, 13f, 17f, 13f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(7f, 3f)
                curveTo(7.55169f, 3f, 8.03569f, 3.02256f, 8.4541f, 3.05762f)
                curveTo(9.81753f, 3.17195f, 10.828f, 4.18247f, 10.9424f, 5.5459f)
                curveTo(10.9774f, 5.96431f, 11f, 6.44831f, 11f, 7f)
                curveTo(11f, 7.55169f, 10.9774f, 8.03569f, 10.9424f, 8.4541f)
                curveTo(10.828f, 9.81753f, 9.81753f, 10.828f, 8.4541f, 10.9424f)
                curveTo(8.03569f, 10.9774f, 7.55169f, 11f, 7f, 11f)
                curveTo(6.44831f, 11f, 5.96431f, 10.9774f, 5.5459f, 10.9424f)
                curveTo(4.18247f, 10.828f, 3.17195f, 9.81753f, 3.05762f, 8.4541f)
                curveTo(3.02256f, 8.03569f, 3f, 7.55169f, 3f, 7f)
                curveTo(3f, 6.44831f, 3.02256f, 5.96431f, 3.05762f, 5.5459f)
                curveTo(3.17195f, 4.18247f, 4.18247f, 3.17195f, 5.5459f, 3.05762f)
                curveTo(5.96431f, 3.02256f, 6.44831f, 3f, 7f, 3f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17f, 3f)
                curveTo(17.5517f, 3f, 18.0357f, 3.02256f, 18.4541f, 3.05762f)
                curveTo(19.8175f, 3.17195f, 20.828f, 4.18247f, 20.9424f, 5.5459f)
                curveTo(20.9774f, 5.96431f, 21f, 6.44831f, 21f, 7f)
                curveTo(21f, 7.55169f, 20.9774f, 8.03569f, 20.9424f, 8.4541f)
                curveTo(20.828f, 9.81753f, 19.8175f, 10.828f, 18.4541f, 10.9424f)
                curveTo(18.0357f, 10.9774f, 17.5517f, 11f, 17f, 11f)
                curveTo(16.4483f, 11f, 15.9643f, 10.9774f, 15.5459f, 10.9424f)
                curveTo(14.1825f, 10.828f, 13.172f, 9.81753f, 13.0576f, 8.4541f)
                curveTo(13.0226f, 8.03569f, 13f, 7.55169f, 13f, 7f)
                curveTo(13f, 6.44831f, 13.0226f, 5.96431f, 13.0576f, 5.5459f)
                curveTo(13.172f, 4.18247f, 14.1825f, 3.17195f, 15.5459f, 3.05762f)
                curveTo(15.9643f, 3.02256f, 16.4483f, 3f, 17f, 3f)
                close()
            }
        }.also { _grid = it }

    /** `heart.svg` */
    val Heart: ImageVector
        get() = _heart ?: icon("Heart", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.68373f, 15.8572f)
                curveTo(2.40265f, 12.2774f, 2.76209f, 10.005f, 3.8686f, 7.96229f)
                curveTo(5.35549f, 5.21814f, 9.8925f, 4.64373f, 11.7907f, 9.38167f)
                curveTo(11.8626f, 9.56122f, 12.1373f, 9.56122f, 12.2093f, 9.38167f)
                curveTo(14.1075f, 4.64373f, 18.6445f, 5.21814f, 20.1314f, 7.96229f)
                curveTo(21.2379f, 10.005f, 21.5973f, 12.2774f, 19.3163f, 15.8572f)
                curveTo(18.4463f, 17.2225f, 16.8057f, 18.6142f, 15.2982f, 19.713f)
                curveTo(13.3231f, 21.1527f, 10.6769f, 21.1527f, 8.70175f, 19.713f)
                curveTo(7.1943f, 18.6142f, 5.55374f, 17.2225f, 4.68373f, 15.8572f)
                close()
            }
        }.also { _heart = it }

    /** `help-circle.svg` */
    val HelpCircle: ImageVector
        get() = _helpcircle ?: icon("HelpCircle") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(20.827f, 10.244f)
                curveTo(19.862f, 5.401f, 15.089f, 2.207f, 10.244f, 3.173f)
                curveTo(5.401f, 4.138f, 2.207f, 8.911f, 3.173f, 13.756f)
                curveTo(4.138f, 18.599f, 8.911f, 21.793f, 13.756f, 20.827f)
                curveTo(18.599f, 19.862f, 21.793f, 15.089f, 20.827f, 10.244f)
                close()
                moveTo(10.224f, 9.977f)
                curveTo(10.026f, 10.83f, 8.862f, 11.016f, 8.401f, 10.278f)
                curveTo(8.188f, 9.937f, 8.241f, 9.517f, 8.303f, 9.139f)
                curveTo(8.502f, 7.943f, 9.279f, 6.903f, 10.371f, 6.373f)
                curveTo(13.512f, 4.849f, 16.855f, 8.133f, 15.413f, 11.296f)
                curveTo(14.96f, 12.288f, 14.126f, 12.841f, 13.311f, 13.513f)
                curveTo(12.964f, 13.799f, 12.623f, 14.193f, 12.166f, 14.286f)
                curveTo(11.456f, 14.43f, 10.897f, 13.741f, 11.025f, 13.076f)
                curveTo(11.096f, 12.709f, 11.399f, 12.502f, 11.667f, 12.28f)
                curveTo(12.144f, 11.886f, 12.833f, 11.373f, 13.258f, 10.964f)
                curveTo(13.413f, 10.815f, 13.534f, 10.617f, 13.616f, 10.419f)
                curveTo(14.196f, 9.02f, 12.744f, 7.493f, 11.331f, 8.134f)
                curveTo(10.798f, 8.376f, 10.4f, 8.827f, 10.284f, 9.409f)
                curveTo(10.246f, 9.598f, 10.267f, 9.79f, 10.224f, 9.977f)
                close()
                moveTo(13.247f, 16.582f)
                curveTo(13.183f, 17.23f, 12.666f, 17.75f, 12f, 17.75f)
                curveTo(11.304f, 17.75f, 10.683f, 17.128f, 10.753f, 16.418f)
                curveTo(10.818f, 15.757f, 11.389f, 15.185f, 12.082f, 15.253f)
                curveTo(12.743f, 15.318f, 13.315f, 15.889f, 13.247f, 16.582f)
                close()
            }
        }.also { _helpcircle = it }

    /** `home-2.svg` */
    val Home2: ImageVector
        get() = _home2 ?: icon("Home2") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.1836f, 4.1529f)
                curveTo(11.836f, 3.75345f, 12.6592f, 3.76116f, 13.304f, 4.17275f)
                lineTo(21.1128f, 9.15708f)
                curveTo(21.9555f, 9.69497f, 21.5745f, 11f, 20.5747f, 11f)
                horizontalLineTo(19.4475f)
                curveTo(19.1927f, 11f, 18.9787f, 11.1916f, 18.9506f, 11.4448f)
                lineTo(18.1977f, 18.2209f)
                curveTo(18.0851f, 19.2337f, 17.229f, 20f, 16.2099f, 20f)
                horizontalLineTo(15f)
                curveTo(14.4477f, 20f, 14f, 19.5523f, 14f, 19f)
                verticalLineTo(16f)
                curveTo(14f, 14.8954f, 13.1046f, 14f, 12f, 14f)
                curveTo(10.8954f, 14f, 10f, 14.8954f, 10f, 16f)
                verticalLineTo(19f)
                curveTo(10f, 19.5523f, 9.55229f, 20f, 9f, 20f)
                horizontalLineTo(7.79009f)
                curveTo(6.77099f, 20f, 5.91486f, 19.2337f, 5.80232f, 18.2209f)
                lineTo(5.04942f, 11.4448f)
                curveTo(5.02129f, 11.1916f, 4.80725f, 11f, 4.55248f, 11f)
                horizontalLineTo(3.54848f)
                curveTo(2.53896f, 11f, 2.16535f, 9.67427f, 3.02632f, 9.14715f)
                lineTo(11.1836f, 4.1529f)
                close()
            }
        }.also { _home2 = it }

    /** `home.svg` */
    val Home: ImageVector
        get() = _home ?: icon("Home") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.77051f, 4.4777f)
                curveTo(10.9622f, 3.15367f, 13.0378f, 3.15367f, 14.2295f, 4.4777f)
                lineTo(18.7354f, 9.48356f)
                curveTo(20.2381f, 11.1532f, 21.5955f, 13.0258f, 21.8867f, 15.2531f)
                curveTo(21.9562f, 15.7851f, 22f, 16.371f, 22f, 17.0002f)
                curveTo(22f, 18.297f, 21.8128f, 19.4069f, 21.6006f, 20.2492f)
                curveTo(21.323f, 21.3511f, 20.2818f, 22.0002f, 19.1455f, 22.0002f)
                horizontalLineTo(15f)
                verticalLineTo(17.0002f)
                curveTo(15f, 15.3433f, 13.6569f, 14.0002f, 12f, 14.0002f)
                curveTo(10.3431f, 14.0002f, 9f, 15.3433f, 9f, 17.0002f)
                verticalLineTo(22.0002f)
                horizontalLineTo(4.85449f)
                curveTo(3.71818f, 22.0002f, 2.677f, 21.3511f, 2.39941f, 20.2492f)
                curveTo(2.18723f, 19.4069f, 2.00003f, 18.297f, 2f, 17.0002f)
                curveTo(2f, 16.371f, 2.04376f, 15.7851f, 2.11328f, 15.2531f)
                curveTo(2.40448f, 13.0258f, 3.76194f, 11.1532f, 5.26465f, 9.48356f)
                lineTo(9.77051f, 4.4777f)
                close()
            }
        }.also { _home = it }

    /** `horizontal-video.svg` */
    val HorizontalVideo: ImageVector
        get() = _horizontalvideo ?: icon("HorizontalVideo") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 5f)
                curveTo(14.6701f, 5f, 16.6331f, 5.18344f, 17.9463f, 5.37207f)
                curveTo(19.2739f, 5.56278f, 20.3396f, 6.46392f, 20.6113f, 7.77734f)
                curveTo(20.8193f, 8.78255f, 21f, 10.1802f, 21f, 12f)
                curveTo(21f, 13.8198f, 20.8193f, 15.2175f, 20.6113f, 16.2227f)
                curveTo(20.3396f, 17.5361f, 19.2739f, 18.4372f, 17.9463f, 18.6279f)
                curveTo(16.6331f, 18.8166f, 14.6701f, 19f, 12f, 19f)
                curveTo(9.32993f, 19f, 7.36692f, 18.8166f, 6.05371f, 18.6279f)
                curveTo(4.72608f, 18.4372f, 3.66044f, 17.5361f, 3.38867f, 16.2227f)
                curveTo(3.1807f, 15.2175f, 3f, 13.8198f, 3f, 12f)
                curveTo(3f, 10.1802f, 3.1807f, 8.78255f, 3.38867f, 7.77734f)
                curveTo(3.66044f, 6.46392f, 4.72608f, 5.56278f, 6.05371f, 5.37207f)
                curveTo(7.36692f, 5.18344f, 9.32993f, 5f, 12f, 5f)
                close()
                moveTo(12.7236f, 10.2637f)
                curveTo(11.3775f, 9.47842f, 10.7041f, 9.08584f, 10.2021f, 9.37402f)
                curveTo(9.70021f, 9.66232f, 9.7002f, 10.4415f, 9.7002f, 12f)
                curveTo(9.7002f, 13.5585f, 9.70021f, 14.3377f, 10.2021f, 14.626f)
                curveTo(10.7041f, 14.9142f, 11.3775f, 14.5216f, 12.7236f, 13.7363f)
                curveTo(14.0515f, 12.9617f, 14.7158f, 12.5743f, 14.7158f, 12f)
                curveTo(14.7158f, 11.4257f, 14.0515f, 11.0383f, 12.7236f, 10.2637f)
                close()
            }
        }.also { _horizontalvideo = it }

    /** `info-box.svg` */
    val InfoBox: ImageVector
        get() = _infobox ?: icon("InfoBox") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5279f, 18.5279f, 20.5476f, 15.8049f, 20.8214f)
                curveTo(14.7483f, 20.9276f, 13.4833f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(12.0002f, 11.0001f)
                curveTo(11.4479f, 11.0001f, 11.0002f, 11.4478f, 11.0002f, 12.0001f)
                verticalLineTo(17.0001f)
                curveTo(11.0002f, 17.5524f, 11.4479f, 18.0001f, 12.0002f, 18.0001f)
                curveTo(12.5523f, 18f, 13.0001f, 17.5523f, 13.0002f, 17.0001f)
                verticalLineTo(12.0001f)
                curveTo(13.0002f, 11.4479f, 12.5524f, 11.0002f, 12.0002f, 11.0001f)
                close()
                moveTo(12.0002f, 7.00012f)
                curveTo(11.4479f, 7.00012f, 11.0002f, 7.44784f, 11.0002f, 8.00012f)
                curveTo(11.0002f, 8.55235f, 11.4479f, 9.00012f, 12.0002f, 9.00012f)
                curveTo(12.5523f, 9.00002f, 13.0001f, 8.55229f, 13.0002f, 8.00012f)
                curveTo(13.0002f, 7.4479f, 12.5524f, 7.00022f, 12.0002f, 7.00012f)
                close()
            }
        }.also { _infobox = it }

    /** `info.svg` */
    val Info: ImageVector
        get() = _info ?: icon("Info") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5279f, 18.5279f, 20.5476f, 15.8049f, 20.8214f)
                curveTo(14.7483f, 20.9276f, 13.4833f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(12.0002f, 11.0001f)
                curveTo(11.4479f, 11.0001f, 11.0002f, 11.4478f, 11.0002f, 12.0001f)
                verticalLineTo(17.0001f)
                curveTo(11.0002f, 17.5524f, 11.4479f, 18.0001f, 12.0002f, 18.0001f)
                curveTo(12.5523f, 18f, 13.0001f, 17.5523f, 13.0002f, 17.0001f)
                verticalLineTo(12.0001f)
                curveTo(13.0002f, 11.4479f, 12.5524f, 11.0002f, 12.0002f, 11.0001f)
                close()
                moveTo(12.0002f, 7.00012f)
                curveTo(11.4479f, 7.00012f, 11.0002f, 7.44784f, 11.0002f, 8.00012f)
                curveTo(11.0002f, 8.55235f, 11.4479f, 9.00012f, 12.0002f, 9.00012f)
                curveTo(12.5523f, 9.00002f, 13.0001f, 8.55229f, 13.0002f, 8.00012f)
                curveTo(13.0002f, 7.4479f, 12.5524f, 7.00022f, 12.0002f, 7.00012f)
                close()
            }
        }.also { _info = it }

    /** `lightbulb.svg` */
    val Lightbulb: ImageVector
        get() = _lightbulb ?: icon("Lightbulb") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.188f, 12.143f)
                curveTo(7.695f, 12.998f, 8.216f, 15.255f, 9.03f, 15.706f)
                curveTo(9.632f, 16.039f, 10.835f, 15.857f, 11.52f, 15.857f)
                curveTo(12.298f, 15.857f, 14.348f, 16.067f, 14.97f, 15.706f)
                curveTo(15.638f, 15.318f, 16.121f, 13.684f, 16.431f, 12.98f)
                curveTo(16.725f, 12.312f, 17.133f, 11.704f, 17.406f, 11.029f)
                curveTo(18.147f, 9.2f, 17.9f, 7.072f, 16.759f, 5.462f)
                curveTo(14.119f, 1.737f, 8.339f, 2.392f, 6.603f, 6.618f)
                curveTo(5.826f, 8.508f, 6.174f, 10.432f, 7.188f, 12.143f)
                close()
                moveTo(10.326f, 17.711f)
                curveTo(8.94f, 17.895f, 8.554f, 19.883f, 9.662f, 20.666f)
                curveTo(10.469f, 21.237f, 12.567f, 21.02f, 13.532f, 20.938f)
                curveTo(14.964f, 20.816f, 15.496f, 18.919f, 14.396f, 18.014f)
                curveTo(13.653f, 17.403f, 11.256f, 17.588f, 10.326f, 17.711f)
                close()
            }
        }.also { _lightbulb = it }

    /** `link.svg` */
    val Link: ImageVector
        get() = _link ?: icon("Link") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.41486f, 10.4288f)
                curveTo(10.0007f, 9.84317f, 10.9502f, 9.84305f, 11.5359f, 10.4288f)
                curveTo(12.1213f, 11.0145f, 12.1214f, 11.9642f, 11.5359f, 12.5499f)
                curveTo(11.4573f, 12.6285f, 11.3825f, 12.7053f, 11.3123f, 12.7803f)
                curveTo(10.7511f, 13.3802f, 10.7058f, 14.382f, 11.5516f, 15.3262f)
                curveTo(11.905f, 15.7208f, 12.3279f, 16.1699f, 12.8279f, 16.67f)
                curveTo(13.1446f, 16.9867f, 13.4407f, 17.2728f, 13.7156f, 17.5294f)
                curveTo(14.9194f, 18.6526f, 16.2835f, 18.6265f, 16.9481f, 17.962f)
                curveTo(17.5537f, 17.3563f, 17.8146f, 16.911f, 17.9227f, 16.6329f)
                curveTo(18.023f, 16.3745f, 17.9984f, 16.2477f, 17.9901f, 16.212f)
                curveTo(17.9777f, 16.1598f, 17.9503f, 16.1146f, 17.9178f, 16.0772f)
                curveTo(17.9104f, 16.0687f, 17.9034f, 16.0617f, 17.8983f, 16.0567f)
                curveTo(17.8942f, 16.0528f, 17.8914f, 16.0489f, 17.8914f, 16.0489f)
                curveTo(17.8914f, 16.0489f, 17.896f, 16.0534f, 17.9031f, 16.0587f)
                curveTo(17.9073f, 16.0618f, 17.9129f, 16.0656f, 17.9197f, 16.0704f)
                curveTo(17.9233f, 16.0728f, 17.9281f, 16.0762f, 17.9324f, 16.0792f)
                curveTo(17.9344f, 16.0805f, 17.9362f, 16.0826f, 17.9383f, 16.084f)
                lineTo(17.9432f, 16.086f)
                curveTo(17.2542f, 15.6295f, 17.0636f, 14.7014f, 17.5184f, 14.0108f)
                curveTo(17.9741f, 13.3192f, 18.9048f, 13.1276f, 19.5965f, 13.5831f)
                lineTo(19.0154f, 14.4649f)
                curveTo(19.5693f, 13.6248f, 19.5964f, 13.5854f, 19.5984f, 13.584f)
                lineTo(19.6004f, 13.586f)
                lineTo(19.6053f, 13.5889f)
                curveTo(19.608f, 13.5908f, 19.6111f, 13.5927f, 19.6141f, 13.5948f)
                curveTo(19.6203f, 13.599f, 19.6272f, 13.6043f, 19.6346f, 13.6094f)
                curveTo(19.6493f, 13.6197f, 19.6667f, 13.6318f, 19.6854f, 13.6456f)
                curveTo(19.7227f, 13.6731f, 19.7684f, 13.7085f, 19.8192f, 13.751f)
                curveTo(19.9203f, 13.8359f, 20.0479f, 13.954f, 20.1815f, 14.1075f)
                curveTo(20.4475f, 14.4133f, 20.7595f, 14.8856f, 20.91f, 15.5264f)
                curveTo(21.2358f, 16.915f, 20.6871f, 18.4659f, 19.0701f, 20.0831f)
                curveTo(16.796f, 22.3572f, 13.5047f, 21.4347f, 11.6697f, 19.7227f)
                curveTo(11.3691f, 19.4422f, 11.0477f, 19.132f, 10.7068f, 18.7911f)
                curveTo(10.1685f, 18.2527f, 9.70715f, 17.7637f, 9.31622f, 17.3272f)
                curveTo(7.74455f, 15.5723f, 7.20766f, 12.7765f, 9.12189f, 10.7305f)
                curveTo(9.21489f, 10.6311f, 9.31292f, 10.5307f, 9.41486f, 10.4288f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.98126f, 4.11236f)
                curveTo(8.25544f, 1.83832f, 11.5468f, 2.76169f, 13.3817f, 4.47369f)
                curveTo(13.6822f, 4.75411f, 14.0038f, 5.06359f, 14.3445f, 5.40435f)
                curveTo(14.8829f, 5.94267f, 15.3433f, 6.43278f, 15.7342f, 6.8692f)
                curveTo(17.3058f, 8.62396f, 17.8434f, 11.4189f, 15.9295f, 13.4649f)
                curveTo(15.8365f, 13.5644f, 15.7385f, 13.6656f, 15.6365f, 13.7676f)
                curveTo(15.0507f, 14.3532f, 14.1012f, 14.3534f, 13.5154f, 13.7676f)
                curveTo(12.93f, 13.1819f, 12.9299f, 12.2322f, 13.5154f, 11.6465f)
                curveTo(13.594f, 11.5679f, 13.6688f, 11.4911f, 13.7391f, 11.4161f)
                curveTo(14.3003f, 10.8162f, 14.3455f, 9.8144f, 13.4998f, 8.87018f)
                curveTo(13.1464f, 8.47557f, 12.7235f, 8.02648f, 12.2234f, 7.52643f)
                curveTo(11.9067f, 7.20969f, 11.6098f, 6.92368f, 11.3348f, 6.66705f)
                curveTo(10.1311f, 5.54404f, 8.76787f, 5.57001f, 8.10333f, 6.23443f)
                curveTo(7.49772f, 6.84008f, 7.23681f, 7.28536f, 7.12872f, 7.56353f)
                curveTo(7.02884f, 7.82069f, 7.05288f, 7.9471f, 7.06134f, 7.98346f)
                curveTo(7.07362f, 8.0358f, 7.10101f, 8.08172f, 7.13361f, 8.1192f)
                curveTo(7.14099f, 8.12767f, 7.14803f, 8.13475f, 7.15314f, 8.13971f)
                curveTo(7.15729f, 8.14373f, 7.15997f, 8.14752f, 7.15997f, 8.14752f)
                curveTo(7.15997f, 8.14752f, 7.15563f, 8.1432f, 7.14825f, 8.13775f)
                curveTo(7.14398f, 8.1346f, 7.13862f, 8.12991f, 7.13165f, 8.12506f)
                curveTo(7.12813f, 8.1226f, 7.12326f, 8.12015f, 7.11896f, 8.11725f)
                curveTo(7.11702f, 8.11594f, 7.11518f, 8.11381f, 7.1131f, 8.11236f)
                lineTo(7.10822f, 8.11041f)
                curveTo(7.79714f, 8.56694f, 7.98684f, 9.495f, 7.53204f, 10.1856f)
                curveTo(7.07615f, 10.877f, 6.14652f, 11.068f, 5.45489f, 10.6124f)
                lineTo(6.03497f, 9.73053f)
                curveTo(5.48312f, 10.5677f, 5.45518f, 10.6107f, 5.45294f, 10.6124f)
                lineTo(5.45099f, 10.6104f)
                lineTo(5.44611f, 10.6075f)
                curveTo(5.44328f, 10.6056f, 5.44041f, 10.6027f, 5.43732f, 10.6006f)
                curveTo(5.43111f, 10.5964f, 5.42405f, 10.592f, 5.41681f, 10.587f)
                curveTo(5.4021f, 10.5767f, 5.38472f, 10.5646f, 5.36603f, 10.5508f)
                curveTo(5.32868f, 10.5233f, 5.28305f, 10.488f, 5.23224f, 10.4454f)
                curveTo(5.1311f, 10.3605f, 5.00352f, 10.2424f, 4.86993f, 10.0889f)
                curveTo(4.60388f, 9.7831f, 4.2919f, 9.3108f, 4.14142f, 8.66998f)
                curveTo(3.81555f, 7.28129f, 4.36396f, 5.72972f, 5.98126f, 4.11236f)
                close()
            }
        }.also { _link = it }

    /** `list.svg` */
    val List: ImageVector
        get() = _list ?: icon("List") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 3f)
                curveTo(13.483f, 3.00001f, 14.7481f, 3.07251f, 15.8047f, 3.17871f)
                curveTo(18.5276f, 3.45246f, 20.5473f, 5.47153f, 20.8213f, 8.19434f)
                curveTo(20.9275f, 9.25103f, 21f, 10.5167f, 21f, 12f)
                curveTo(21f, 13.483f, 20.9275f, 14.7481f, 20.8213f, 15.8047f)
                curveTo(20.5475f, 18.5277f, 18.5277f, 20.5475f, 15.8047f, 20.8213f)
                curveTo(14.7481f, 20.9275f, 13.483f, 21f, 12f, 21f)
                curveTo(10.5168f, 21f, 9.251f, 20.9275f, 8.19434f, 20.8213f)
                curveTo(5.47156f, 20.5473f, 3.45246f, 18.5276f, 3.17871f, 15.8047f)
                curveTo(3.0725f, 14.7481f, 3f, 13.483f, 3f, 12f)
                curveTo(3f, 10.5167f, 3.07248f, 9.25103f, 3.17871f, 8.19434f)
                curveTo(3.45264f, 5.4717f, 5.47172f, 3.45267f, 8.19434f, 3.17871f)
                curveTo(9.251f, 3.07248f, 10.5168f, 3.00001f, 12f, 3f)
                close()
                moveTo(11.5f, 15f)
                curveTo(10.1892f, 15f, 9.21877f, 15.0253f, 8.5625f, 15.0518f)
                curveTo(7.86067f, 15.0801f, 7f, 15.2977f, 7f, 16f)
                curveTo(7f, 16.7023f, 7.86067f, 16.9199f, 8.5625f, 16.9482f)
                curveTo(9.21877f, 16.9747f, 10.1892f, 17f, 11.5f, 17f)
                curveTo(12.8108f, 17f, 13.7812f, 16.9747f, 14.4375f, 16.9482f)
                curveTo(15.1393f, 16.9199f, 16f, 16.7023f, 16f, 16f)
                curveTo(16f, 15.2977f, 15.1393f, 15.0801f, 14.4375f, 15.0518f)
                curveTo(13.7812f, 15.0253f, 12.8108f, 15f, 11.5f, 15f)
                close()
                moveTo(10.5f, 11f)
                curveTo(9.59007f, 11f, 8.89128f, 11.0199f, 8.38867f, 11.043f)
                curveTo(7.73172f, 11.0732f, 7f, 11.3424f, 7f, 12f)
                curveTo(7f, 12.6576f, 7.73172f, 12.9268f, 8.38867f, 12.957f)
                curveTo(8.89128f, 12.9801f, 9.59007f, 13f, 10.5f, 13f)
                curveTo(11.4099f, 13f, 12.1087f, 12.9801f, 12.6113f, 12.957f)
                curveTo(13.2683f, 12.9268f, 14f, 12.6576f, 14f, 12f)
                curveTo(14f, 11.3424f, 13.2683f, 11.0732f, 12.6113f, 11.043f)
                curveTo(12.1087f, 11.0199f, 11.4099f, 11f, 10.5f, 11f)
                close()
                moveTo(12f, 7f)
                curveTo(10.4872f, 7f, 9.38276f, 7.02718f, 8.65332f, 7.05469f)
                curveTo(7.92733f, 7.08208f, 7f, 7.27351f, 7f, 8f)
                curveTo(7f, 8.72649f, 7.92733f, 8.91792f, 8.65332f, 8.94531f)
                curveTo(9.38276f, 8.97282f, 10.4872f, 9f, 12f, 9f)
                curveTo(13.5128f, 9f, 14.6172f, 8.97282f, 15.3467f, 8.94531f)
                curveTo(16.0727f, 8.91792f, 17f, 8.72649f, 17f, 8f)
                curveTo(17f, 7.27351f, 16.0727f, 7.08208f, 15.3467f, 7.05469f)
                curveTo(14.6172f, 7.02718f, 13.5128f, 7f, 12f, 7f)
                close()
            }
        }.also { _list = it }

    /** `lock.svg` */
    val Lock: ImageVector
        get() = _lock ?: icon("Lock", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.3242f, 3.86597f)
                curveTo(15.6401f, 4.03712f, 17.8282f, 6.8295f, 17.96f, 10.2146f)
                curveTo(17.9802f, 10.7348f, 17.9905f, 11.2945f, 17.9951f, 11.8943f)
                curveTo(18.6507f, 11.9382f, 19.1124f, 12.0357f, 19.5f, 12.2595f)
                curveTo(19.9559f, 12.5228f, 20.3344f, 12.9013f, 20.5977f, 13.3572f)
                curveTo(20.9996f, 14.0533f, 21f, 14.9879f, 21f, 16.8572f)
                curveTo(21f, 18.7264f, 20.9996f, 19.661f, 20.5977f, 20.3572f)
                curveTo(20.3344f, 20.8131f, 19.9559f, 21.1916f, 19.5f, 21.4548f)
                curveTo(18.8038f, 21.8568f, 17.8692f, 21.8572f, 16f, 21.8572f)
                horizontalLineTo(8f)
                curveTo(6.13077f, 21.8572f, 5.19615f, 21.8568f, 4.5f, 21.4548f)
                curveTo(4.04408f, 21.1916f, 3.66561f, 20.8131f, 3.40234f, 20.3572f)
                curveTo(3.00042f, 19.661f, 3f, 18.7264f, 3f, 16.8572f)
                curveTo(3f, 14.9879f, 3.00042f, 14.0533f, 3.40234f, 13.3572f)
                curveTo(3.66561f, 12.9013f, 4.04408f, 12.5228f, 4.5f, 12.2595f)
                curveTo(4.88741f, 12.0358f, 5.34881f, 11.9383f, 6.00391f, 11.8943f)
                curveTo(6.00568f, 11.6703f, 6.00663f, 11.4519f, 6.01074f, 11.239f)
                lineTo(6.04004f, 10.2146f)
                curveTo(6.17609f, 6.72035f, 8.5031f, 3.85718f, 12f, 3.85718f)
                lineTo(12.3242f, 3.86597f)
                close()
                moveTo(12f, 6.85718f)
                curveTo(10.5026f, 6.85718f, 9.12777f, 8.02866f, 9.03809f, 10.3308f)
                curveTo(9.01972f, 10.8024f, 9.00974f, 11.311f, 9.00488f, 11.8572f)
                horizontalLineTo(14.9951f)
                curveTo(14.9903f, 11.311f, 14.9803f, 10.8024f, 14.9619f, 10.3308f)
                curveTo(14.8722f, 8.02866f, 13.4974f, 6.85718f, 12f, 6.85718f)
                close()
            }
        }.also { _lock = it }

    /** `login.svg` */
    val Login: ImageVector
        get() = _login ?: icon("Login") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.8756f, 3f)
                curveTo(14.6036f, 3f, 13.5941f, 3.14324f, 12.8307f, 3.32129f)
                curveTo(11.8191f, 3.55721f, 11.1206f, 4.32479f, 10.8209f, 5.28711f)
                curveTo(10.7029f, 5.66615f, 10.922f, 6.04257f, 11.2028f, 6.32324f)
                lineTo(14.9752f, 10.0957f)
                curveTo(15.9515f, 11.072f, 15.9514f, 12.6555f, 14.9752f, 13.6318f)
                lineTo(11.2028f, 17.4043f)
                curveTo(11.0946f, 17.5124f, 10.9788f, 17.6079f, 10.8571f, 17.6914f)
                curveTo(10.7382f, 17.7729f, 10.6637f, 17.9096f, 10.6803f, 18.0527f)
                curveTo(10.8265f, 19.3117f, 11.5964f, 20.3908f, 12.8307f, 20.6787f)
                curveTo(13.5941f, 20.8568f, 14.6036f, 21f, 15.8756f, 21f)
                curveTo(17.1477f, 21f, 18.1571f, 20.8568f, 18.9205f, 20.6787f)
                curveTo(20.1548f, 20.3908f, 20.9247f, 19.3117f, 21.0709f, 18.0527f)
                curveTo(21.2233f, 16.7401f, 21.3756f, 14.7432f, 21.3756f, 12f)
                curveTo(21.3756f, 9.25683f, 21.2233f, 7.25991f, 21.0709f, 5.94727f)
                curveTo(20.9247f, 4.68832f, 20.1548f, 3.60916f, 18.9205f, 3.32129f)
                curveTo(18.1571f, 3.14324f, 17.1477f, 3f, 15.8756f, 3f)
                close()
                moveTo(9.64319f, 7.38281f)
                curveTo(9.25275f, 6.99259f, 8.61863f, 6.99267f, 8.22815f, 7.38281f)
                curveTo(7.83769f, 7.77327f, 7.83782f, 8.40731f, 8.22815f, 8.79785f)
                lineTo(10.3707f, 10.9385f)
                curveTo(8.15256f, 10.8418f, 5.93358f, 10.7462f, 3.71545f, 10.6494f)
                curveTo(3.58831f, 10.6439f, 3.46076f, 10.6384f, 3.33362f, 10.6328f)
                curveTo(2.98014f, 10.6172f, 2.64126f, 10.744f, 2.39124f, 10.9941f)
                curveTo(2.14123f, 11.2439f, 2.00066f, 11.5966f, 2.00061f, 11.9658f)
                curveTo(2.00067f, 12.3348f, 2.1405f, 12.6878f, 2.39026f, 12.9375f)
                curveTo(2.64028f, 13.1876f, 2.98012f, 13.3145f, 3.33362f, 13.2988f)
                curveTo(3.46076f, 13.2933f, 3.58831f, 13.2878f, 3.71545f, 13.2822f)
                curveTo(5.86231f, 13.1886f, 8.00992f, 13.0946f, 10.1569f, 13.001f)
                lineTo(8.22815f, 14.9297f)
                curveTo(7.83803f, 15.3202f, 7.83794f, 15.9533f, 8.22815f, 16.3438f)
                curveTo(8.61867f, 16.7343f, 9.25266f, 16.7343f, 9.64319f, 16.3438f)
                lineTo(13.4156f, 12.5703f)
                curveTo(13.8059f, 12.1798f, 13.8061f, 11.5467f, 13.4156f, 11.1562f)
                lineTo(9.64319f, 7.38281f)
                close()
            }
        }.also { _login = it }

    /** `logout.svg` */
    val Logout: ImageVector
        get() = _logout ?: icon("Logout") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.5f, 3f)
                curveTo(8.77204f, 3f, 9.7815f, 3.14324f, 10.5449f, 3.32129f)
                curveTo(11.7792f, 3.60916f, 12.5491f, 4.68832f, 12.6953f, 5.94727f)
                curveTo(12.7404f, 6.33543f, 12.7854f, 6.78351f, 12.8262f, 7.29297f)
                curveTo(12.891f, 8.10446f, 12.1921f, 8.76206f, 11.3828f, 8.67383f)
                curveTo(11.2557f, 8.65998f, 11.128f, 8.64666f, 11.001f, 8.63281f)
                curveTo(10.1171f, 8.53511f, 9.26865f, 8.80021f, 8.64355f, 9.42676f)
                curveTo(8.0185f, 10.0502f, 7.66803f, 10.9842f, 7.66797f, 11.9658f)
                curveTo(7.66803f, 12.9475f, 8.0185f, 13.8815f, 8.64355f, 14.5049f)
                curveTo(9.26864f, 15.1314f, 10.1171f, 15.3965f, 11.001f, 15.2988f)
                curveTo(11.128f, 15.285f, 11.2557f, 15.2717f, 11.3828f, 15.2578f)
                curveTo(12.1939f, 15.1694f, 12.8945f, 15.8263f, 12.8311f, 16.6396f)
                curveTo(12.789f, 17.177f, 12.7423f, 17.6476f, 12.6953f, 18.0527f)
                curveTo(12.5491f, 19.3117f, 11.7792f, 20.3908f, 10.5449f, 20.6787f)
                curveTo(9.7815f, 20.8568f, 8.77204f, 21f, 7.5f, 21f)
                curveTo(6.22796f, 21f, 5.2185f, 20.8568f, 4.45508f, 20.6787f)
                curveTo(3.22079f, 20.3908f, 2.45087f, 19.3117f, 2.30469f, 18.0527f)
                curveTo(2.15229f, 16.7401f, 2f, 14.7432f, 2f, 12f)
                curveTo(2f, 9.25683f, 2.15229f, 7.25991f, 2.30469f, 5.94727f)
                curveTo(2.45087f, 4.68832f, 3.22079f, 3.60916f, 4.45508f, 3.32129f)
                curveTo(5.2185f, 3.14324f, 6.22795f, 3f, 7.5f, 3f)
                close()
                moveTo(15.8955f, 7.38379f)
                curveTo(16.286f, 6.99352f, 16.9191f, 6.99349f, 17.3096f, 7.38379f)
                lineTo(21.083f, 11.1572f)
                curveTo(21.473f, 11.5477f, 21.4732f, 12.1809f, 21.083f, 12.5713f)
                lineTo(17.3096f, 16.3438f)
                curveTo(16.919f, 16.734f, 16.2859f, 16.7342f, 15.8955f, 16.3438f)
                curveTo(15.5052f, 15.9533f, 15.5053f, 15.3202f, 15.8955f, 14.9297f)
                lineTo(17.8242f, 13.001f)
                curveTo(15.677f, 13.0946f, 13.5289f, 13.1886f, 11.3818f, 13.2822f)
                curveTo(11.2547f, 13.2878f, 11.1272f, 13.2933f, 11f, 13.2988f)
                curveTo(10.6465f, 13.3144f, 10.3066f, 13.1877f, 10.0566f, 12.9375f)
                curveTo(9.80697f, 12.6878f, 9.66705f, 12.3347f, 9.66699f, 11.9658f)
                curveTo(9.66704f, 11.5968f, 9.80779f, 11.2439f, 10.0576f, 10.9941f)
                curveTo(10.3076f, 10.7441f, 10.6466f, 10.6173f, 11f, 10.6328f)
                curveTo(11.1272f, 10.6384f, 11.2547f, 10.6439f, 11.3818f, 10.6494f)
                curveTo(13.5999f, 10.7461f, 15.819f, 10.8418f, 18.0371f, 10.9385f)
                lineTo(15.8955f, 8.79785f)
                curveTo(15.5052f, 8.40741f, 15.5053f, 7.77428f, 15.8955f, 7.38379f)
                close()
            }
        }.also { _logout = it }

    /** `mail.svg` */
    val Mail: ImageVector
        get() = _mail ?: icon("Mail") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.8209f, 9.96069f)
                curveTo(19.3285f, 9.56573f, 19.5824f, 9.36825f, 19.8275f, 9.32533f)
                curveTo(20.2399f, 9.25312f, 20.6872f, 9.47184f, 20.8834f, 9.84165f)
                curveTo(21f, 10.0615f, 21f, 10.3743f, 21f, 11f)
                verticalLineTo(13f)
                curveTo(21f, 15.8284f, 20.9998f, 17.2424f, 20.1211f, 18.1211f)
                curveTo(19.2424f, 18.9998f, 17.8284f, 19f, 15f, 19f)
                horizontalLineTo(9f)
                curveTo(6.17157f, 19f, 4.75759f, 18.9998f, 3.87891f, 18.1211f)
                curveTo(3.00023f, 17.2424f, 3f, 15.8284f, 3f, 13f)
                verticalLineTo(11f)
                curveTo(3f, 10.3746f, 3f, 10.0619f, 3.1167f, 9.84206f)
                curveTo(3.3129f, 9.47239f, 3.76001f, 9.25373f, 4.17226f, 9.32582f)
                curveTo(4.41747f, 9.3687f, 4.67108f, 9.56597f, 5.1783f, 9.96049f)
                lineTo(8.31641f, 12.4014f)
                curveTo(10.4831f, 14.0865f, 13.5169f, 14.0865f, 15.6836f, 12.4014f)
                lineTo(18.8209f, 9.96069f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15f, 5f)
                curveTo(17.8284f, 5f, 19.2424f, 5.00023f, 20.1211f, 5.87891f)
                curveTo(20.2211f, 5.97894f, 20.3086f, 6.08663f, 20.3871f, 6.20186f)
                curveTo(20.3891f, 6.20476f, 20.3885f, 6.20878f, 20.3857f, 6.21094f)
                lineTo(14.4561f, 10.8232f)
                curveTo(13.0116f, 11.9467f, 10.9884f, 11.9467f, 9.54395f, 10.8232f)
                lineTo(3.61426f, 6.21094f)
                curveTo(3.61113f, 6.20851f, 3.61013f, 6.20447f, 3.61236f, 6.2012f)
                curveTo(3.69086f, 6.08606f, 3.77893f, 5.97888f, 3.87891f, 5.87891f)
                curveTo(4.75759f, 5.00023f, 6.17157f, 5f, 9f, 5f)
                horizontalLineTo(15f)
                close()
            }
        }.also { _mail = it }

    /** `map-pin.svg` */
    val MapPin: ImageVector
        get() = _mappin ?: icon("MapPin") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3f)
                curveTo(16.4182f, 3f, 19.9999f, 5.99992f, 20f, 11.3887f)
                curveTo(20f, 15.5477f, 15.2346f, 19.6077f, 13.0596f, 21.2441f)
                curveTo(12.4257f, 21.7209f, 11.5743f, 21.7209f, 10.9404f, 21.2441f)
                curveTo(8.76543f, 19.6077f, 4f, 15.5477f, 4f, 11.3887f)
                curveTo(4.0001f, 5.99992f, 7.58178f, 3f, 12f, 3f)
                close()
                moveTo(12f, 7f)
                curveTo(10.3431f, 7f, 9f, 8.34315f, 9f, 10f)
                curveTo(9f, 11.6569f, 10.3431f, 13f, 12f, 13f)
                curveTo(13.6569f, 13f, 15f, 11.6569f, 15f, 10f)
                curveTo(15f, 8.34315f, 13.6569f, 7f, 12f, 7f)
                close()
            }
        }.also { _mappin = it }

    /** `menu.svg` */
    val Menu: ImageVector
        get() = _menu ?: icon("Menu") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 17f)
                curveTo(14.4721f, 17f, 15.2628f, 17.0428f, 16.4287f, 17.085f)
                curveTo(17.5426f, 17.1253f, 19f, 17.3855f, 19f, 18.5f)
                curveTo(19f, 19.6145f, 17.5426f, 19.8747f, 16.4287f, 19.915f)
                curveTo(15.2628f, 19.9572f, 14.4721f, 20f, 12f, 20f)
                curveTo(9.52788f, 20f, 8.73718f, 19.9572f, 7.57129f, 19.915f)
                curveTo(6.45743f, 19.8747f, 5f, 19.6145f, 5f, 18.5f)
                curveTo(5f, 17.3855f, 6.45743f, 17.1253f, 7.57129f, 17.085f)
                curveTo(8.73718f, 17.0428f, 9.52788f, 17f, 12f, 17f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 11f)
                curveTo(14.4721f, 11f, 14.2628f, 11.0428f, 15.4287f, 11.085f)
                curveTo(16.5426f, 11.1253f, 18f, 11.3855f, 18f, 12.5f)
                curveTo(18f, 13.6145f, 16.5426f, 13.8747f, 15.4287f, 13.915f)
                curveTo(14.2628f, 13.9572f, 14.4721f, 14f, 12f, 14f)
                curveTo(9.52788f, 14f, 9.73718f, 13.9572f, 8.57129f, 13.915f)
                curveTo(7.45743f, 13.8747f, 6f, 13.6145f, 6f, 12.5f)
                curveTo(6f, 11.3855f, 7.45743f, 11.1253f, 8.57129f, 11.085f)
                curveTo(9.73718f, 11.0428f, 9.52788f, 11f, 12f, 11f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 5f)
                curveTo(14.4721f, 5f, 16.2628f, 5.04283f, 17.4287f, 5.08496f)
                curveTo(18.5426f, 5.12527f, 20f, 5.38551f, 20f, 6.5f)
                curveTo(20f, 7.61449f, 18.5426f, 7.87473f, 17.4287f, 7.91504f)
                curveTo(16.2628f, 7.95717f, 14.4721f, 8f, 12f, 8f)
                curveTo(9.52788f, 8f, 7.73718f, 7.95717f, 6.57129f, 7.91504f)
                curveTo(5.45743f, 7.87473f, 4f, 7.61449f, 4f, 6.5f)
                curveTo(4f, 5.38551f, 5.45743f, 5.12527f, 6.57129f, 5.08496f)
                curveTo(7.73718f, 5.04283f, 9.52788f, 5f, 12f, 5f)
                close()
            }
        }.also { _menu = it }

    /** `metro.svg` */
    val Metro: ImageVector
        get() = _metro ?: icon("Metro") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.1123f, 6.35449f)
                curveTo(16.6566f, 6.39971f, 16.9784f, 6.76704f, 17.1133f, 6.97461f)
                curveTo(17.258f, 7.19741f, 17.3324f, 7.43725f, 17.375f, 7.60742f)
                curveTo(17.4645f, 7.96534f, 17.5063f, 8.40806f, 17.5283f, 8.84863f)
                curveTo(17.5735f, 9.75193f, 17.543f, 10.9242f, 17.4863f, 12.0576f)
                curveTo(17.4292f, 13.1998f, 17.3443f, 14.3387f, 17.2734f, 15.1895f)
                curveTo(17.2379f, 15.6154f, 17.2057f, 15.9706f, 17.1826f, 16.2197f)
                curveTo(17.1711f, 16.3442f, 17.1618f, 16.4425f, 17.1553f, 16.5098f)
                curveTo(17.152f, 16.5433f, 17.1492f, 16.5693f, 17.1475f, 16.5869f)
                curveTo(17.1466f, 16.5956f, 17.146f, 16.6028f, 17.1455f, 16.6074f)
                curveTo(17.1453f, 16.6095f, 17.1445f, 16.6123f, 17.1445f, 16.6123f)
                verticalLineTo(16.6143f)
                curveTo(17.0813f, 17.2461f, 16.5175f, 17.7074f, 15.8857f, 17.6445f)
                curveTo(15.254f, 17.5812f, 14.7933f, 17.0176f, 14.8564f, 16.3857f)
                verticalLineTo(16.3799f)
                curveTo(14.8568f, 16.3759f, 14.8576f, 16.3695f, 14.8584f, 16.3613f)
                curveTo(14.86f, 16.3449f, 14.8621f, 16.3202f, 14.8652f, 16.2881f)
                curveTo(14.8715f, 16.2235f, 14.8813f, 16.1282f, 14.8926f, 16.0068f)
                curveTo(14.9151f, 15.7638f, 14.9466f, 15.4157f, 14.9814f, 14.998f)
                curveTo(15.0512f, 14.1614f, 15.1341f, 13.05f, 15.1895f, 11.9424f)
                curveTo(15.2152f, 11.4268f, 15.2327f, 10.9193f, 15.2422f, 10.4453f)
                curveTo(15.1658f, 10.5831f, 15.0868f, 10.7238f, 15.0078f, 10.8672f)
                curveTo(14.6278f, 11.5566f, 14.2167f, 12.3049f, 13.8398f, 12.8779f)
                curveTo(13.6534f, 13.1614f, 13.4439f, 13.4507f, 13.2227f, 13.6807f)
                curveTo(13.1118f, 13.7959f, 12.9676f, 13.9273f, 12.7939f, 14.0361f)
                curveTo(12.6268f, 14.1408f, 12.3513f, 14.2753f, 12f, 14.2754f)
                curveTo(11.649f, 14.2753f, 11.3742f, 14.1408f, 11.207f, 14.0361f)
                curveTo(11.0333f, 13.9273f, 10.8892f, 13.7959f, 10.7783f, 13.6807f)
                curveTo(10.557f, 13.4507f, 10.3476f, 13.1615f, 10.1611f, 12.8779f)
                curveTo(9.78425f, 12.3049f, 9.37316f, 11.5567f, 8.99316f, 10.8672f)
                curveTo(8.9142f, 10.7239f, 8.83416f, 10.584f, 8.75781f, 10.4463f)
                curveTo(8.76729f, 10.9201f, 8.78577f, 11.4271f, 8.81152f, 11.9424f)
                curveTo(8.86689f, 13.05f, 8.94983f, 14.1614f, 9.01953f, 14.998f)
                curveTo(9.05433f, 15.4157f, 9.08583f, 15.7638f, 9.1084f, 16.0068f)
                curveTo(9.11967f, 16.1282f, 9.1295f, 16.2235f, 9.13574f, 16.2881f)
                curveTo(9.13884f, 16.3202f, 9.14097f, 16.3449f, 9.14258f, 16.3613f)
                curveTo(9.14338f, 16.3695f, 9.14413f, 16.3759f, 9.14453f, 16.3799f)
                verticalLineTo(16.3857f)
                curveTo(9.20759f, 17.0174f, 8.74674f, 17.581f, 8.11523f, 17.6445f)
                curveTo(7.52269f, 17.7038f, 6.99023f, 17.3017f, 6.87402f, 16.7305f)
                lineTo(6.85645f, 16.6143f)
                verticalLineTo(16.6123f)
                curveTo(6.85645f, 16.6123f, 6.85568f, 16.6095f, 6.85547f, 16.6074f)
                curveTo(6.85501f, 16.6028f, 6.85437f, 16.5956f, 6.85352f, 16.5869f)
                curveTo(6.85178f, 16.5693f, 6.84894f, 16.5433f, 6.8457f, 16.5098f)
                curveTo(6.83921f, 16.4425f, 6.82992f, 16.3442f, 6.81836f, 16.2197f)
                curveTo(6.79524f, 15.9707f, 6.76303f, 15.6154f, 6.72754f, 15.1895f)
                curveTo(6.65666f, 14.3387f, 6.57175f, 13.1998f, 6.51465f, 12.0576f)
                curveTo(6.45799f, 10.9242f, 6.4275f, 9.75192f, 6.47266f, 8.84863f)
                curveTo(6.49469f, 8.40803f, 6.5375f, 7.96533f, 6.62695f, 7.60742f)
                curveTo(6.66953f, 7.43721f, 6.74303f, 7.19731f, 6.8877f, 6.97461f)
                curveTo(7.03167f, 6.75316f, 7.38829f, 6.34961f, 8.00098f, 6.34961f)
                lineTo(8.12891f, 6.35547f)
                curveTo(8.41897f, 6.38263f, 8.64776f, 6.49731f, 8.79395f, 6.58887f)
                curveTo(8.96759f, 6.6977f, 9.11179f, 6.82915f, 9.22266f, 6.94434f)
                curveTo(9.44392f, 7.17431f, 9.65337f, 7.46357f, 9.83984f, 7.74707f)
                curveTo(10.2167f, 8.32009f, 10.6278f, 9.06835f, 11.0078f, 9.75781f)
                curveTo(11.3679f, 10.4113f, 11.7037f, 11.0157f, 12f, 11.4824f)
                curveTo(12.2964f, 11.0157f, 12.6329f, 10.4114f, 12.9932f, 9.75781f)
                curveTo(13.3732f, 9.06832f, 13.7843f, 8.32007f, 14.1611f, 7.74707f)
                curveTo(14.3476f, 7.46354f, 14.557f, 7.17429f, 14.7783f, 6.94434f)
                curveTo(14.8892f, 6.82913f, 15.0333f, 6.69766f, 15.207f, 6.58887f)
                curveTo(15.3743f, 6.48418f, 15.6497f, 6.34961f, 16.001f, 6.34961f)
                lineTo(16.1123f, 6.35449f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 1.5f)
                curveTo(17.799f, 1.5f, 22.5f, 6.20101f, 22.5f, 12f)
                curveTo(22.5f, 17.799f, 17.799f, 22.5f, 12f, 22.5f)
                curveTo(6.20101f, 22.5f, 1.5f, 17.799f, 1.5f, 12f)
                curveTo(1.5f, 6.20101f, 6.20101f, 1.5f, 12f, 1.5f)
                close()
                moveTo(12f, 3.7998f)
                curveTo(7.47126f, 3.7998f, 3.7998f, 7.47126f, 3.7998f, 12f)
                curveTo(3.7998f, 16.5287f, 7.47126f, 20.2002f, 12f, 20.2002f)
                curveTo(16.5287f, 20.2002f, 20.2002f, 16.5287f, 20.2002f, 12f)
                curveTo(20.2002f, 7.47126f, 16.5287f, 3.7998f, 12f, 3.7998f)
                close()
            }
        }.also { _metro = it }

    /** `minus.svg` */
    val Minus: ImageVector
        get() = _minus ?: icon("Minus") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.00046f)
                curveTo(16.9706f, 3.00046f, 21f, 7.02989f, 21f, 12.0005f)
                curveTo(20.9998f, 16.9708f, 16.9704f, 21.0005f, 12f, 21.0005f)
                curveTo(7.02959f, 21.0005f, 3.00024f, 16.9708f, 3f, 12.0005f)
                curveTo(3f, 7.02989f, 7.02944f, 3.00046f, 12f, 3.00046f)
                close()
                moveTo(8f, 11.0005f)
                curveTo(7.44772f, 11.0005f, 7f, 11.4482f, 7f, 12.0005f)
                curveTo(7.00024f, 12.5525f, 7.44787f, 13.0005f, 8f, 13.0005f)
                horizontalLineTo(15.9648f)
                lineTo(16.0664f, 12.9956f)
                curveTo(16.5707f, 12.9445f, 16.9646f, 12.5181f, 16.9648f, 12.0005f)
                curveTo(16.9648f, 11.4826f, 16.5708f, 11.0564f, 16.0664f, 11.0053f)
                lineTo(15.9648f, 11.0005f)
                horizontalLineTo(8f)
                close()
            }
        }.also { _minus = it }

    /** `moon.svg` */
    val Moon: ImageVector
        get() = _moon ?: icon("Moon", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11f, 3.85718f)
                curveTo(11.7891f, 3.85718f, 12.0004f, 5.04248f, 11.4641f, 5.62132f)
                curveTo(10.5555f, 6.60206f, 10f, 7.91462f, 10f, 9.35718f)
                curveTo(10f, 12.3947f, 12.4624f, 14.8572f, 15.5f, 14.8572f)
                curveTo(16.9423f, 14.8572f, 18.2542f, 14.3018f, 19.2346f, 13.3934f)
                curveTo(19.8136f, 12.8568f, 20.9996f, 13.0677f, 21f, 13.8572f)
                curveTo(21.0027f, 18.8277f, 16.9706f, 21.8572f, 12f, 21.8572f)
                curveTo(7.02944f, 21.8572f, 3f, 17.8277f, 3f, 12.8572f)
                curveTo(3f, 7.88661f, 6.02944f, 3.85718f, 11f, 3.85718f)
                close()
            }
        }.also { _moon = it }

    /** `multiples-screens.svg` */
    val MultiplesScreens: ImageVector
        get() = _multiplesscreens ?: icon("MultiplesScreens") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3f, 14f)
                curveTo(3f, 11.1715f, 3f, 9.75733f, 3.87868f, 8.87865f)
                curveTo(4.75736f, 7.99997f, 6.17158f, 7.99997f, 9.00001f, 7.99997f)
                horizontalLineTo(12f)
                curveTo(14.8284f, 7.99997f, 16.2427f, 7.99997f, 17.1213f, 8.87865f)
                curveTo(18f, 9.75733f, 18f, 11.1715f, 18f, 14f)
                verticalLineTo(14f)
                curveTo(18f, 16.8284f, 18f, 18.2426f, 17.1213f, 19.1213f)
                curveTo(16.2427f, 20f, 14.8284f, 20f, 12f, 20f)
                horizontalLineTo(9.00001f)
                curveTo(6.17158f, 20f, 4.75736f, 20f, 3.87868f, 19.1213f)
                curveTo(3f, 18.2426f, 3f, 16.8284f, 3f, 14f)
                verticalLineTo(14f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.5f, 4f)
                curveTo(17.8456f, 4f, 19.0182f, 4.00018f, 19.8262f, 4.62012f)
                curveTo(20.0342f, 4.77971f, 20.2203f, 4.96584f, 20.3799f, 5.17383f)
                curveTo(20.9998f, 5.98175f, 21f, 7.15443f, 21f, 9.5f)
                curveTo(21f, 11.8456f, 20.9998f, 13.0182f, 20.3799f, 13.8262f)
                curveTo(20.2203f, 14.0342f, 20.0342f, 14.2203f, 19.8262f, 14.3799f)
                curveTo(19.7236f, 14.4586f, 19.615f, 14.5269f, 19.499f, 14.5869f)
                curveTo(19.4993f, 14.3954f, 19.5f, 14.1998f, 19.5f, 14f)
                curveTo(19.5f, 12.6284f, 19.5033f, 11.4488f, 19.377f, 10.5088f)
                curveTo(19.2448f, 9.52552f, 18.9461f, 8.58285f, 18.1816f, 7.81836f)
                curveTo(17.4173f, 7.05399f, 16.4753f, 6.75528f, 15.4922f, 6.62305f)
                curveTo(14.5521f, 6.49665f, 13.3718f, 6.5f, 12f, 6.5f)
                horizontalLineTo(9f)
                curveTo(8.3208f, 6.5f, 7.68865f, 6.49817f, 7.10938f, 6.5127f)
                curveTo(7.19515f, 5.95114f, 7.34865f, 5.52761f, 7.62012f, 5.17383f)
                curveTo(7.77971f, 4.96584f, 7.96584f, 4.77971f, 8.17383f, 4.62012f)
                curveTo(8.98175f, 4.00018f, 10.1544f, 4f, 12.5f, 4f)
                horizontalLineTo(15.5f)
                close()
            }
        }.also { _multiplesscreens = it }

    /** `newspaper.svg` */
    val Newspaper: ImageVector
        get() = _newspaper ?: icon("Newspaper") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(5.95996f, 4.79896f)
                curveTo(6.34982f, 4.3725f, 7.02326f, 4.37816f, 7.40527f, 4.81166f)
                lineTo(9.33301f, 7.00013f)
                lineTo(10.5215f, 5.67494f)
                curveTo(11.2219f, 4.89377f, 11.5725f, 4.50308f, 12.0215f, 4.50502f)
                curveTo(12.4703f, 4.50723f, 12.8173f, 4.90068f, 13.5107f, 5.68763f)
                lineTo(14.667f, 7.00013f)
                lineTo(16.6318f, 4.80775f)
                curveTo(17.0189f, 4.37639f, 17.6946f, 4.37663f, 18.082f, 4.80775f)
                curveTo(19.3668f, 6.23734f, 20.2053f, 8.01318f, 20.4463f, 9.92006f)
                curveTo(20.7065f, 11.9791f, 21f, 14.6091f, 21f, 16.0001f)
                curveTo(21f, 16.6288f, 20.9403f, 17.1944f, 20.8506f, 17.6886f)
                curveTo(20.7087f, 18.4699f, 20.6372f, 18.861f, 19.9609f, 19.5275f)
                curveTo(19.2848f, 20.1938f, 18.7378f, 20.2856f, 17.6436f, 20.4679f)
                curveTo(16.0815f, 20.7282f, 13.9761f, 21.0001f, 12f, 21.0001f)
                curveTo(10.0239f, 21.0001f, 7.91847f, 20.7282f, 6.35645f, 20.4679f)
                curveTo(5.2622f, 20.2856f, 4.71517f, 20.1938f, 4.03906f, 19.5275f)
                curveTo(3.36282f, 18.861f, 3.29127f, 18.4699f, 3.14941f, 17.6886f)
                curveTo(3.0597f, 17.1944f, 3.00002f, 16.6288f, 3f, 16.0001f)
                curveTo(3f, 14.6168f, 3.2897f, 12.0081f, 3.54883f, 9.95424f)
                curveTo(3.79212f, 8.0261f, 4.64872f, 6.23338f, 5.95996f, 4.79896f)
                close()
                moveTo(7.59961f, 10.0001f)
                curveTo(7.48645f, 10.0001f, 7.30124f, 9.9977f, 7.1377f, 10.0197f)
                curveTo(6.94511f, 10.0456f, 6.64151f, 10.1203f, 6.38086f, 10.381f)
                curveTo(6.12034f, 10.6416f, 6.04543f, 10.9453f, 6.01953f, 11.1378f)
                curveTo(5.99761f, 11.3013f, 5.99999f, 11.4867f, 6f, 11.5997f)
                verticalLineTo(14.4005f)
                curveTo(5.99999f, 14.5137f, 5.99759f, 14.6991f, 6.01953f, 14.8624f)
                curveTo(6.04547f, 15.055f, 6.12039f, 15.3588f, 6.38086f, 15.6193f)
                curveTo(6.64148f, 15.8798f, 6.94516f, 15.9547f, 7.1377f, 15.9806f)
                curveTo(7.30123f, 16.0026f, 7.48647f, 16.0001f, 7.59961f, 16.0001f)
                horizontalLineTo(10.4004f)
                curveTo(10.5135f, 16.0001f, 10.6988f, 16.0026f, 10.8623f, 15.9806f)
                curveTo(11.0548f, 15.9547f, 11.3585f, 15.8798f, 11.6191f, 15.6193f)
                curveTo(11.8797f, 15.3587f, 11.9545f, 15.055f, 11.9805f, 14.8624f)
                curveTo(12.0024f, 14.6991f, 12f, 14.5137f, 12f, 14.4005f)
                verticalLineTo(11.5997f)
                curveTo(12f, 11.4867f, 12.0024f, 11.3013f, 11.9805f, 11.1378f)
                curveTo(11.9546f, 10.9453f, 11.8796f, 10.6416f, 11.6191f, 10.381f)
                curveTo(11.3585f, 10.1204f, 11.0549f, 10.0456f, 10.8623f, 10.0197f)
                curveTo(10.6987f, 9.9977f, 10.5135f, 10.0001f, 10.4004f, 10.0001f)
                horizontalLineTo(7.59961f)
                close()
                moveTo(15f, 14.0001f)
                curveTo(14.4478f, 14.0002f, 14f, 14.4479f, 14f, 15.0001f)
                curveTo(14.0002f, 15.5522f, 14.4479f, 16.0001f, 15f, 16.0001f)
                horizontalLineTo(17f)
                curveTo(17.5522f, 16.0001f, 17.9998f, 15.5522f, 18f, 15.0001f)
                curveTo(18f, 14.4479f, 17.5523f, 14.0001f, 17f, 14.0001f)
                horizontalLineTo(15f)
                close()
                moveTo(15f, 10.0001f)
                curveTo(14.4478f, 10.0002f, 14f, 10.4479f, 14f, 11.0001f)
                curveTo(14.0002f, 11.5522f, 14.4479f, 12.0001f, 15f, 12.0001f)
                horizontalLineTo(17f)
                curveTo(17.5522f, 12.0001f, 17.9998f, 11.5522f, 18f, 11.0001f)
                curveTo(18f, 10.4479f, 17.5523f, 10.0001f, 17f, 10.0001f)
                horizontalLineTo(15f)
                close()
            }
        }.also { _newspaper = it }

    /** `palette.svg` */
    val Palette: ImageVector
        get() = _palette ?: icon("Palette", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.2432f, 3.85718f)
                curveTo(17.3475f, 3.85745f, 22.5648f, 8.07142f, 20.5615f, 12.8572f)
                curveTo(19.1729f, 16.1744f, 14.1433f, 14.7708f, 12.7051f, 16.3572f)
                curveTo(11.0115f, 18.2256f, 15.4772f, 21.8572f, 9.93164f, 21.8572f)
                curveTo(5.10708f, 21.857f, 3f, 17.8276f, 3f, 12.8572f)
                curveTo(3f, 7.88661f, 7.13857f, 3.85718f, 12.2432f, 3.85718f)
                close()
                moveTo(8f, 13.8572f)
                curveTo(6.89543f, 13.8572f, 6f, 14.7526f, 6f, 15.8572f)
                curveTo(6f, 16.9617f, 6.89543f, 17.8572f, 8f, 17.8572f)
                curveTo(9.10457f, 17.8572f, 10f, 16.9617f, 10f, 15.8572f)
                curveTo(10f, 14.7526f, 9.10457f, 13.8572f, 8f, 13.8572f)
                close()
                moveTo(9f, 7.85718f)
                curveTo(7.89543f, 7.85718f, 7f, 8.75261f, 7f, 9.85718f)
                curveTo(7f, 10.9617f, 7.89543f, 11.8572f, 9f, 11.8572f)
                curveTo(10.1046f, 11.8572f, 11f, 10.9617f, 11f, 9.85718f)
                curveTo(11f, 8.75261f, 10.1046f, 7.85718f, 9f, 7.85718f)
                close()
                moveTo(15f, 6.85718f)
                curveTo(13.8954f, 6.85718f, 13f, 7.75261f, 13f, 8.85718f)
                curveTo(13f, 9.96175f, 13.8954f, 10.8572f, 15f, 10.8572f)
                curveTo(16.1046f, 10.8572f, 17f, 9.96175f, 17f, 8.85718f)
                curveTo(17f, 7.75261f, 16.1046f, 6.85718f, 15f, 6.85718f)
                close()
            }
        }.also { _palette = it }

    /** `paper.svg` */
    val Paper: ImageVector
        get() = _paper ?: icon("Paper") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 7.82767f)
                curveTo(12f, 10.0368f, 13.7909f, 11.8277f, 16f, 11.8277f)
                verticalLineTo(11.8277f)
                curveTo(16.9319f, 11.8277f, 17.3978f, 11.8277f, 17.7654f, 11.9799f)
                curveTo(18.2554f, 12.1829f, 18.6448f, 12.5722f, 18.8478f, 13.0623f)
                curveTo(19f, 13.4298f, 19f, 13.8958f, 19f, 14.8277f)
                verticalLineTo(14.9995f)
                curveTo(19f, 17.828f, 18.9998f, 19.2429f, 18.1211f, 20.1216f)
                curveTo(17.2424f, 21f, 15.8282f, 20.9995f, 13f, 20.9995f)
                horizontalLineTo(11f)
                curveTo(8.17185f, 20.9995f, 6.7576f, 21f, 5.87891f, 20.1216f)
                curveTo(5.00023f, 19.2429f, 5f, 17.828f, 5f, 14.9995f)
                verticalLineTo(10.9995f)
                curveTo(5f, 8.19114f, 4.9999f, 6.78668f, 5.67383f, 5.77786f)
                curveTo(5.96558f, 5.34122f, 6.34074f, 4.96615f, 6.77734f, 4.67435f)
                curveTo(7.16635f, 4.41442f, 7.61421f, 4.25462f, 8.17873f, 4.15637f)
                curveTo(9.71708f, 3.88863f, 10.4863f, 3.75476f, 11.1691f, 4.24675f)
                curveTo(11.2422f, 4.29938f, 11.3338f, 4.37647f, 11.3982f, 4.4394f)
                curveTo(12f, 5.0278f, 12f, 5.96109f, 12f, 7.82767f)
                verticalLineTo(7.82767f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14f, 6.3647f)
                curveTo(14f, 5.36076f, 14f, 4.8588f, 14.3043f, 4.72935f)
                curveTo(14.6085f, 4.59991f, 14.9702f, 4.94801f, 15.6935f, 5.64422f)
                lineTo(18.4857f, 8.33181f)
                curveTo(18.8016f, 8.63591f, 18.987f, 9.03324f, 18.9934f, 9.47169f)
                verticalLineTo(9.47169f)
                curveTo(18.9961f, 9.6578f, 18.8456f, 9.82767f, 18.6594f, 9.82767f)
                horizontalLineTo(16f)
                lineTo(15.7959f, 9.81693f)
                curveTo(14.7872f, 9.71464f, 14f, 8.8633f, 14f, 7.82767f)
                verticalLineTo(6.3647f)
                close()
            }
        }.also { _paper = it }

    /** `papillon-app.svg` */
    val PapillonApp: ImageVector
        get() = _papillonapp ?: icon("PapillonApp", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0002f, 3.28589f)
                curveTo(13.4833f, 3.28589f, 14.7483f, 3.35838f, 15.8049f, 3.4646f)
                curveTo(18.5278f, 3.73835f, 20.5476f, 5.75735f, 20.8215f, 8.48022f)
                curveTo(20.8548f, 8.81136f, 20.8819f, 9.16352f, 20.9074f, 9.53589f)
                lineTo(20.8351f, 9.50562f)
                lineTo(20.7189f, 9.46753f)
                curveTo(20.1433f, 9.3033f, 19.6089f, 9.50708f, 19.2375f, 9.73999f)
                curveTo(18.8314f, 9.99467f, 18.4572f, 10.3784f, 18.1213f, 10.8142f)
                curveTo(17.944f, 11.0441f, 17.7671f, 11.3019f, 17.593f, 11.5847f)
                curveTo(17.2152f, 10.689f, 16.6581f, 9.70684f, 15.8703f, 8.75171f)
                curveTo(14.8019f, 7.45658f, 13.5838f, 6.43286f, 12.4426f, 5.84546f)
                curveTo(11.874f, 5.55283f, 11.2778f, 5.34482f, 10.6994f, 5.29663f)
                curveTo(10.1135f, 5.24794f, 9.47583f, 5.3617f, 8.96014f, 5.80151f)
                curveTo(8.44968f, 6.23721f, 8.22423f, 6.86052f, 8.14667f, 7.44409f)
                curveTo(8.06791f, 8.03708f, 8.12424f, 8.69515f, 8.27557f, 9.35718f)
                curveTo(8.34788f, 9.67338f, 8.44464f, 9.99967f, 8.56366f, 10.3308f)
                curveTo(8.26667f, 10.3681f, 7.98173f, 10.4183f, 7.71307f, 10.4822f)
                curveTo(7.09135f, 10.6301f, 6.50395f, 10.861f, 6.03241f, 11.2009f)
                curveTo(5.55529f, 11.5451f, 5.14648f, 12.0427f, 5.03143f, 12.7058f)
                curveTo(4.91665f, 13.3681f, 5.13255f, 13.9756f, 5.46307f, 14.4617f)
                curveTo(5.79024f, 14.9427f, 6.26329f, 15.3617f, 6.79706f, 15.7166f)
                curveTo(7.8675f, 16.428f, 9.34918f, 16.9907f, 10.9894f, 17.2849f)
                curveTo(12.6639f, 17.5852f, 14.2586f, 17.4295f, 15.4846f, 17.0789f)
                curveTo(15.336f, 17.7566f, 15.2321f, 18.4025f, 15.1808f, 18.9832f)
                curveTo(15.1249f, 19.6175f, 15.1249f, 20.2286f, 15.2209f, 20.7361f)
                curveTo(15.2462f, 20.8696f, 15.2812f, 21.0092f, 15.3293f, 21.1482f)
                curveTo(14.3746f, 21.2299f, 13.2671f, 21.2859f, 12.0002f, 21.2859f)
                curveTo(10.5169f, 21.2859f, 9.25124f, 21.2134f, 8.19452f, 21.1072f)
                curveTo(5.47162f, 20.8333f, 3.45265f, 18.8135f, 3.17889f, 16.0906f)
                curveTo(3.07268f, 15.034f, 3.00019f, 13.769f, 3.00018f, 12.2859f)
                curveTo(3.00018f, 10.8026f, 3.07266f, 9.53694f, 3.17889f, 8.48022f)
                curveTo(3.4528f, 5.75747f, 5.47175f, 3.73847f, 8.19452f, 3.4646f)
                curveTo(9.25124f, 3.35836f, 10.5169f, 3.28589f, 12.0002f, 3.28589f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.9943f, 11.699f)
                curveTo(20.0034f, 11.8746f, 20.0024f, 12.0901f, 19.9836f, 12.3464f)
                curveTo(19.9128f, 13.3122f, 19.6222f, 14.6354f, 19.1096f, 16.0681f)
                curveTo(18.5969f, 17.501f, 17.983f, 18.7034f, 17.4279f, 19.488f)
                curveTo(17.3272f, 19.6304f, 17.2308f, 19.7513f, 17.1437f, 19.8552f)
                curveTo(17.1412f, 19.6578f, 17.1495f, 19.4252f, 17.173f, 19.1589f)
                curveTo(17.2649f, 18.118f, 17.5636f, 16.7542f, 18.0392f, 15.3835f)
                curveTo(18.0587f, 15.3388f, 18.0764f, 15.2922f, 18.092f, 15.2439f)
                curveTo(18.1304f, 15.16f, 18.1567f, 15.0762f, 18.1779f, 14.9978f)
                curveTo(18.67f, 13.6742f, 19.2186f, 12.6663f, 19.7053f, 12.0349f)
                curveTo(19.8105f, 11.8984f, 19.9082f, 11.7884f, 19.9943f, 11.699f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.50018f, 12.2615f)
                curveTo(9.76295f, 12.6879f, 10.0611f, 13.109f, 10.3947f, 13.5134f)
                curveTo(11.0882f, 14.3541f, 11.8878f, 14.9899f, 12.7033f, 15.4402f)
                curveTo(12.2652f, 15.4351f, 11.8079f, 15.3995f, 11.343f, 15.3162f)
                curveTo(9.90717f, 15.0586f, 8.69793f, 14.5779f, 7.90448f, 14.0505f)
                curveTo(7.50648f, 13.786f, 7.25344f, 13.5367f, 7.11737f, 13.3367f)
                curveTo(6.98549f, 13.1427f, 6.99977f, 13.0556f, 7.00116f, 13.0476f)
                curveTo(7.0022f, 13.0416f, 7.01554f, 12.9577f, 7.20233f, 12.823f)
                curveTo(7.39492f, 12.6842f, 7.71415f, 12.5384f, 8.17596f, 12.4285f)
                curveTo(8.55807f, 12.3376f, 9.0056f, 12.2804f, 9.50018f, 12.2615f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.1691f, 12.5046f)
                curveTo(13.4558f, 12.7733f, 14.5386f, 13.2157f, 15.2687f, 13.7009f)
                curveTo(15.5802f, 13.908f, 15.8022f, 14.107f, 15.9494f, 14.2791f)
                curveTo(15.6398f, 14.3053f, 15.243f, 14.2735f, 14.7932f, 14.1511f)
                curveTo(13.9507f, 13.9217f, 12.9918f, 13.397f, 12.1691f, 12.5046f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.5334f, 7.28979f)
                curveTo(10.7663f, 7.3092f, 11.1031f, 7.40533f, 11.5275f, 7.62378f)
                curveTo(12.373f, 8.05901f, 13.388f, 8.88549f, 14.3273f, 10.0242f)
                curveTo(14.7166f, 10.4961f, 15.0343f, 10.9745f, 15.2941f, 11.4353f)
                curveTo(14.3909f, 11.0104f, 13.3264f, 10.6725f, 12.1838f, 10.4675f)
                curveTo(11.6842f, 10.3779f, 11.1892f, 10.3192f, 10.7082f, 10.2859f)
                curveTo(10.4863f, 9.80512f, 10.3235f, 9.33933f, 10.2258f, 8.91187f)
                curveTo(10.1109f, 8.40941f, 10.0903f, 8.00004f, 10.1291f, 7.70776f)
                curveTo(10.1692f, 7.40584f, 10.258f, 7.323f, 10.258f, 7.323f)
                curveTo(10.2619f, 7.31968f, 10.2742f, 7.30984f, 10.3098f, 7.30054f)
                curveTo(10.3495f, 7.29017f, 10.4212f, 7.28047f, 10.5334f, 7.28979f)
                close()
            }
        }.also { _papillonapp = it }

    /** `papillon-icon.svg` */
    val PapillonIcon: ImageVector
        get() = _papillonicon ?: icon("PapillonIcon", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.00683f, 3.29655f)
                curveTo(9.61243f, 3.34692f, 10.239f, 3.56593f, 10.8408f, 3.87566f)
                curveTo(12.0484f, 4.49711f, 13.3411f, 5.58222f, 14.4766f, 6.95866f)
                curveTo(15.3482f, 8.01543f, 15.9559f, 9.1017f, 16.3564f, 10.0837f)
                curveTo(16.5627f, 9.74024f, 16.7712f, 9.42969f, 16.9814f, 9.15691f)
                curveTo(17.3373f, 8.69526f, 17.7313f, 8.29196f, 18.1553f, 8.02605f)
                curveTo(18.5436f, 7.78261f, 19.0936f, 7.57552f, 19.6826f, 7.74382f)
                lineTo(19.8008f, 7.78288f)
                lineTo(19.9277f, 7.83659f)
                curveTo(20.5391f, 8.12713f, 20.7835f, 8.74418f, 20.8857f, 9.17155f)
                curveTo(21.0063f, 9.67533f, 21.0223f, 10.2764f, 20.9766f, 10.901f)
                curveTo(20.884f, 12.1647f, 20.5211f, 13.7638f, 19.9297f, 15.4167f)
                curveTo(19.3384f, 17.0693f, 18.6056f, 18.5322f, 17.877f, 19.5622f)
                curveTo(17.517f, 20.071f, 17.123f, 20.5231f, 16.709f, 20.8327f)
                curveTo(16.3328f, 21.114f, 15.6908f, 21.4562f, 14.9795f, 21.193f)
                curveTo(14.5881f, 21.0481f, 14.3367f, 20.7626f, 14.1846f, 20.4987f)
                curveTo(14.0355f, 20.24f, 13.9517f, 19.9534f, 13.9014f, 19.6872f)
                curveTo(13.8006f, 19.1544f, 13.7999f, 18.5095f, 13.8594f, 17.8356f)
                curveTo(13.9165f, 17.1883f, 14.0341f, 16.4637f, 14.2051f, 15.7038f)
                curveTo(14.1903f, 15.7082f, 14.176f, 15.7141f, 14.1611f, 15.7184f)
                curveTo(12.8545f, 16.1025f, 11.1378f, 16.2754f, 9.33398f, 15.9518f)
                curveTo(7.59099f, 15.6392f, 6.01935f, 15.0426f, 4.88672f, 14.2897f)
                curveTo(4.32183f, 13.9142f, 3.82501f, 13.4722f, 3.48242f, 12.9684f)
                curveTo(3.13658f, 12.4597f, 2.91358f, 11.8297f, 3.03223f, 11.1452f)
                curveTo(3.15116f, 10.4595f, 3.57476f, 9.94182f, 4.07422f, 9.58171f)
                curveTo(4.56788f, 9.22592f, 5.18503f, 8.98333f, 5.84277f, 8.82683f)
                curveTo(6.15175f, 8.75332f, 6.48063f, 8.6962f, 6.82519f, 8.65593f)
                curveTo(6.68591f, 8.27836f, 6.57437f, 7.90695f, 6.49219f, 7.54753f)
                curveTo(6.3319f, 6.84651f, 6.27275f, 6.15259f, 6.35547f, 5.52995f)
                curveTo(6.43695f, 4.91686f, 6.67267f, 4.27025f, 7.20019f, 3.81999f)
                curveTo(7.733f, 3.36537f, 8.3938f, 3.24561f, 9.00683f, 3.29655f)
                close()
                moveTo(18.9805f, 9.91179f)
                curveTo(18.8622f, 10.023f, 18.7218f, 10.1748f, 18.5654f, 10.3776f)
                curveTo(18.0399f, 11.0594f, 17.4512f, 12.1444f, 16.9238f, 13.5651f)
                curveTo(16.9015f, 13.647f, 16.8744f, 13.7342f, 16.834f, 13.821f)
                curveTo(16.8191f, 13.8671f, 16.8026f, 13.9117f, 16.7842f, 13.9548f)
                curveTo(16.2726f, 15.4257f, 15.9504f, 16.8912f, 15.8516f, 18.0114f)
                curveTo(15.8193f, 18.3772f, 15.815f, 18.6852f, 15.8271f, 18.9323f)
                curveTo(15.9511f, 18.7957f, 16.0917f, 18.6224f, 16.2441f, 18.4069f)
                curveTo(16.8406f, 17.5637f, 17.4976f, 16.2752f, 18.0459f, 14.7428f)
                curveTo(18.5941f, 13.2107f, 18.9054f, 11.7932f, 18.9814f, 10.7555f)
                curveTo(19.007f, 10.4066f, 19.0009f, 10.1259f, 18.9805f, 9.91179f)
                close()
                moveTo(7.76953f, 10.5925f)
                curveTo(7.22249f, 10.6111f, 6.72782f, 10.6717f, 6.30566f, 10.7721f)
                curveTo(5.80741f, 10.8907f, 5.45794f, 11.0499f, 5.24316f, 11.2048f)
                curveTo(5.03443f, 11.3553f, 5.00784f, 11.4587f, 5.00293f, 11.487f)
                curveTo(4.99782f, 11.5165f, 4.9886f, 11.6266f, 5.13672f, 11.8444f)
                curveTo(5.28822f, 12.0671f, 5.56516f, 12.3385f, 5.99414f, 12.6237f)
                curveTo(6.84973f, 13.1924f, 8.14901f, 13.7071f, 9.6875f, 13.9831f)
                curveTo(10.2831f, 14.0899f, 10.8663f, 14.127f, 11.418f, 14.1169f)
                curveTo(10.4742f, 13.6363f, 9.54031f, 12.9238f, 8.73926f, 11.9528f)
                curveTo(8.37671f, 11.5133f, 8.05303f, 11.056f, 7.76953f, 10.5925f)
                close()
                moveTo(10.3965f, 10.8132f)
                curveTo(11.3115f, 11.8667f, 12.4049f, 12.4793f, 13.3623f, 12.7399f)
                curveTo(13.862f, 12.8759f, 14.3031f, 12.9108f, 14.6465f, 12.8776f)
                curveTo(14.6783f, 12.8745f, 14.7082f, 12.867f, 14.7373f, 12.863f)
                curveTo(14.579f, 12.6518f, 14.3162f, 12.4002f, 13.9238f, 12.1393f)
                curveTo(13.0992f, 11.5912f, 11.8622f, 11.0955f, 10.3965f, 10.8132f)
                close()
                moveTo(8.84082f, 5.28972f)
                curveTo(8.58841f, 5.26877f, 8.51126f, 5.33019f, 8.49805f, 5.34148f)
                curveTo(8.47904f, 5.35784f, 8.38179f, 5.46329f, 8.33789f, 5.79362f)
                curveTo(8.2952f, 6.11538f, 8.31864f, 6.55998f, 8.44238f, 7.10124f)
                curveTo(8.5502f, 7.5728f, 8.73106f, 8.08697f, 8.97851f, 8.61687f)
                curveTo(9.50126f, 8.6516f, 10.0397f, 8.71358f, 10.584f, 8.8112f)
                curveTo(11.8774f, 9.04321f, 13.076f, 9.4328f, 14.0713f, 9.92546f)
                curveTo(13.7758f, 9.37538f, 13.4023f, 8.79937f, 12.9336f, 8.23112f)
                curveTo(11.9272f, 7.01107f, 10.8376f, 6.12322f, 9.92578f, 5.65398f)
                curveTo(9.46804f, 5.41841f, 9.10081f, 5.31132f, 8.84082f, 5.28972f)
                close()
            }
        }.also { _papillonicon = it }

    /** `password.svg` */
    val Password: ImageVector
        get() = _password ?: icon("Password", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.5f, 19.8572f)
                verticalLineTo(16.3201f)
                lineTo(7.42578f, 19.2019f)
                curveTo(6.82149f, 19.7682f, 5.87221f, 19.7376f, 5.30566f, 19.1335f)
                curveTo(4.73907f, 18.5292f, 4.76965f, 17.579f, 5.37402f, 17.0125f)
                lineTo(8.20605f, 14.3572f)
                horizontalLineTo(5f)
                curveTo(4.17157f, 14.3572f, 3.5f, 13.6856f, 3.5f, 12.8572f)
                curveTo(3.5f, 12.0288f, 4.17157f, 11.3572f, 5f, 11.3572f)
                horizontalLineTo(8.20605f)
                lineTo(5.37402f, 8.7019f)
                curveTo(4.76966f, 8.13531f, 4.73907f, 7.18518f, 5.30566f, 6.58081f)
                curveTo(5.87219f, 5.97675f, 6.82147f, 5.9462f, 7.42578f, 6.51245f)
                lineTo(10.5f, 9.39331f)
                verticalLineTo(5.85718f)
                curveTo(10.5f, 5.02875f, 11.1716f, 4.35718f, 12f, 4.35718f)
                curveTo(12.8284f, 4.35718f, 13.5f, 5.02875f, 13.5f, 5.85718f)
                verticalLineTo(9.39331f)
                lineTo(16.5742f, 6.51245f)
                curveTo(17.1785f, 5.9462f, 18.1278f, 5.97675f, 18.6943f, 6.58081f)
                curveTo(19.2609f, 7.18518f, 19.2303f, 8.13531f, 18.626f, 8.7019f)
                lineTo(15.7939f, 11.3572f)
                horizontalLineTo(19f)
                curveTo(19.8284f, 11.3572f, 20.5f, 12.0288f, 20.5f, 12.8572f)
                curveTo(20.5f, 13.6856f, 19.8284f, 14.3572f, 19f, 14.3572f)
                horizontalLineTo(15.7939f)
                lineTo(18.626f, 17.0125f)
                curveTo(19.2303f, 17.579f, 19.2609f, 18.5292f, 18.6943f, 19.1335f)
                curveTo(18.1278f, 19.7376f, 17.1785f, 19.7682f, 16.5742f, 19.2019f)
                lineTo(13.5f, 16.3201f)
                verticalLineTo(19.8572f)
                curveTo(13.5f, 20.6856f, 12.8284f, 21.3572f, 12f, 21.3572f)
                curveTo(11.1716f, 21.3572f, 10.5f, 20.6856f, 10.5f, 19.8572f)
                close()
            }
        }.also { _password = it }

    /** `pause.svg` */
    val Pause: ImageVector
        get() = _pause ?: icon("Pause") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.5f, 3f)
                curveTo(9.9f, 3f, 10.5f, 3.8f, 10.5f, 6.2f)
                verticalLineTo(17.8f)
                curveTo(10.5f, 20.2f, 9.9f, 21f, 7.5f, 21f)
                curveTo(5.1f, 21f, 4.5f, 20.2f, 4.5f, 17.8f)
                verticalLineTo(6.2f)
                curveTo(4.5f, 3.8f, 5.1f, 3f, 7.5f, 3f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.5f, 3f)
                curveTo(18.9f, 3f, 19.5f, 3.8f, 19.5f, 6.2f)
                verticalLineTo(17.8f)
                curveTo(19.5f, 20.2f, 18.9f, 21f, 16.5f, 21f)
                curveTo(14.1f, 21f, 13.5f, 20.2f, 13.5f, 17.8f)
                verticalLineTo(6.2f)
                curveTo(13.5f, 3.8f, 14.1f, 3f, 16.5f, 3f)
                close()
            }
        }.also { _pause = it }

    /** `pen-alt.svg` */
    val PenAlt: ImageVector
        get() = _penalt ?: icon("PenAlt", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.1452f, 14.6881f)
                curveTo(19.2125f, 14.6996f, 19.2425f, 14.7092f, 19.3024f, 14.7418f)
                curveTo(19.5308f, 14.8668f, 19.6454f, 15.8872f, 19.8747f, 17.9264f)
                lineTo(19.904f, 18.1861f)
                curveTo(20.0263f, 19.2739f, 20.0877f, 19.8187f, 19.776f, 20.152f)
                curveTo(19.7581f, 20.1711f, 19.7388f, 20.1889f, 19.7194f, 20.2067f)
                curveTo(19.3821f, 20.5146f, 18.8318f, 20.4545f, 17.7311f, 20.3336f)
                lineTo(17.4684f, 20.3053f)
                curveTo(15.4035f, 20.0786f, 14.3706f, 19.9647f, 14.2448f, 19.7389f)
                curveTo(14.2119f, 19.6799f, 14.2017f, 19.6508f, 14.1901f, 19.5846f)
                curveTo(14.1455f, 19.3306f, 14.9363f, 18.5491f, 16.5172f, 16.9869f)
                curveTo(18.0979f, 15.425f, 18.8881f, 14.6442f, 19.1452f, 14.6881f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.3258f, 8.00646f)
                curveTo(12.7905f, 7.54725f, 13.5369f, 7.53459f, 14.0016f, 7.99376f)
                curveTo(15.7018f, 9.67377f, 16.6944f, 10.9274f, 17.2067f, 11.6442f)
                curveTo(17.5142f, 12.0744f, 17.5731f, 12.6182f, 17.318f, 13.0807f)
                curveTo(16.9857f, 13.6829f, 16.3603f, 14.6103f, 15.236f, 15.7213f)
                curveTo(14.1119f, 16.832f, 13.1736f, 17.4495f, 12.5641f, 17.7779f)
                curveTo(12.096f, 18.0301f, 11.5456f, 17.9716f, 11.11f, 17.6676f)
                curveTo(10.3846f, 17.1613f, 9.1157f, 16.1814f, 7.41568f, 14.5016f)
                curveTo(6.95446f, 14.0458f, 6.96717f, 13.3021f, 7.42838f, 12.8463f)
                lineTo(12.3258f, 8.00646f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.49381f, 4.92345f)
                curveTo(9.17538f, 4.50999f, 10.0035f, 4.59817f, 10.6452f, 5.06994f)
                curveTo(11.1971f, 5.47575f, 11.2301f, 6.27692f, 10.7428f, 6.75841f)
                lineTo(6.16275f, 11.2838f)
                curveTo(5.67316f, 11.7676f, 4.87076f, 11.735f, 4.4567f, 11.1852f)
                curveTo(3.97926f, 10.5511f, 3.88978f, 9.73267f, 4.30826f, 9.05919f)
                curveTo(4.67253f, 8.47302f, 5.25909f, 7.6853f, 6.18131f, 6.77404f)
                curveTo(7.10344f, 5.86288f, 7.90061f, 5.28339f, 8.49381f, 4.92345f)
                close()
            }
        }.also { _penalt = it }

    /** `pen.svg` */
    val Pen: ImageVector
        get() = _pen ?: icon("Pen", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 5.42858f)
                curveTo(13.8278f, 5.42858f, 15.1586f, 5.45018f, 16.0338f, 5.47186f)
                curveTo(16.8865f, 5.49298f, 18f, 5.32502f, 18f, 4.47205f)
                curveTo(18f, 4.31594f, 17.9684f, 4.17836f, 17.919f, 4.05863f)
                curveTo(17.697f, 3.52049f, 17.045f, 3.36906f, 16.4669f, 3.30076f)
                curveTo(15.627f, 3.20154f, 14.1608f, 3.08075f, 12f, 3.08075f)
                curveTo(9.83921f, 3.08075f, 8.37298f, 3.20154f, 7.5331f, 3.30076f)
                curveTo(6.95497f, 3.36906f, 6.30302f, 3.52049f, 6.08097f, 4.05863f)
                curveTo(6.03157f, 4.17836f, 6f, 4.31594f, 6f, 4.47205f)
                curveTo(6f, 5.32502f, 7.11353f, 5.49298f, 7.96623f, 5.47186f)
                curveTo(8.84135f, 5.45018f, 10.1722f, 5.42858f, 12f, 5.42858f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 7.42857f)
                curveTo(14.5892f, 7.42857f, 15.8838f, 7.42873f, 16.4725f, 7.78436f)
                curveTo(16.665f, 7.90068f, 16.7339f, 7.9537f, 16.8948f, 8.10831f)
                curveTo(17.3868f, 8.58096f, 17.5762f, 9.53652f, 17.9554f, 11.1197f)
                lineTo(18.6656f, 14.0819f)
                curveTo(18.951f, 15.2733f, 19.0929f, 15.8691f, 18.9334f, 16.4337f)
                curveTo(18.7739f, 16.9984f, 18.3377f, 17.4429f, 17.4646f, 18.3308f)
                lineTo(15.5074f, 20.32f)
                curveTo(15.4644f, 20.3638f, 15.422f, 20.4069f, 15.3801f, 20.4495f)
                curveTo(14.5946f, 21.2479f, 14.2018f, 21.6472f, 13.7049f, 21.4437f)
                curveTo(13.2081f, 21.2403f, 13.2081f, 20.6551f, 13.2081f, 19.4848f)
                verticalLineTo(16.5894f)
                curveTo(13.9293f, 16.1867f, 14.4161f, 15.4373f, 14.4161f, 14.5763f)
                curveTo(14.4161f, 13.2908f, 13.3343f, 12.2484f, 12f, 12.2484f)
                curveTo(10.6657f, 12.2484f, 9.58395f, 13.2907f, 9.58386f, 14.5763f)
                curveTo(9.58386f, 15.4374f, 10.0706f, 16.1867f, 10.7919f, 16.5894f)
                verticalLineTo(19.4848f)
                curveTo(10.7919f, 20.6558f, 10.7919f, 21.2413f, 10.2951f, 21.4448f)
                curveTo(9.79824f, 21.6482f, 9.40528f, 21.2489f, 8.61938f, 20.4501f)
                curveTo(8.57727f, 20.4073f, 8.53462f, 20.364f, 8.49141f, 20.32f)
                lineTo(6.53537f, 18.3308f)
                curveTo(5.66229f, 17.4429f, 5.22612f, 16.9984f, 5.06657f, 16.4337f)
                curveTo(4.90709f, 15.8691f, 5.04901f, 15.2733f, 5.33438f, 14.0819f)
                lineTo(6.04459f, 11.1197f)
                curveTo(6.42377f, 9.53653f, 6.61322f, 8.58096f, 7.10519f, 8.10831f)
                curveTo(7.26608f, 7.95375f, 7.33502f, 7.90066f, 7.52754f, 7.78436f)
                curveTo(8.11627f, 7.42878f, 9.41092f, 7.42857f, 12f, 7.42857f)
                close()
            }
        }.also { _pen = it }

    /** `phone.svg` */
    val Phone: ImageVector
        get() = _phone ?: icon("Phone", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.85718f)
                curveTo(13.8198f, 3.85718f, 15.2175f, 4.03788f, 16.2227f, 4.24585f)
                curveTo(17.5361f, 4.51762f, 18.4372f, 5.58326f, 18.6279f, 6.91089f)
                curveTo(18.8166f, 8.2241f, 19f, 10.1871f, 19f, 12.8572f)
                curveTo(19f, 15.5272f, 18.8166f, 17.4903f, 18.6279f, 18.8035f)
                curveTo(18.4372f, 20.1311f, 17.5361f, 21.1967f, 16.2227f, 21.4685f)
                curveTo(15.2175f, 21.6765f, 13.8198f, 21.8572f, 12f, 21.8572f)
                curveTo(10.1802f, 21.8572f, 8.78255f, 21.6765f, 7.77734f, 21.4685f)
                curveTo(6.46392f, 21.1967f, 5.56278f, 20.1311f, 5.37207f, 18.8035f)
                curveTo(5.18344f, 17.4903f, 5f, 15.5272f, 5f, 12.8572f)
                curveTo(5f, 10.1871f, 5.18344f, 8.22409f, 5.37207f, 6.91089f)
                curveTo(5.56278f, 5.58326f, 6.46392f, 4.51762f, 7.77734f, 4.24585f)
                curveTo(8.78255f, 4.03788f, 10.1802f, 3.85718f, 12f, 3.85718f)
                close()
                moveTo(12f, 15.8572f)
                curveTo(10.8956f, 15.8574f, 10f, 16.7527f, 10f, 17.8572f)
                curveTo(10f, 18.9616f, 10.8956f, 19.857f, 12f, 19.8572f)
                curveTo(13.1044f, 19.8569f, 14f, 18.9616f, 14f, 17.8572f)
                curveTo(14f, 16.7528f, 13.1044f, 15.8574f, 12f, 15.8572f)
                close()
                moveTo(12f, 5.85718f)
                curveTo(11.2869f, 5.85718f, 10.725f, 5.87374f, 10.3047f, 5.89429f)
                curveTo(9.66842f, 5.92541f, 9f, 6.22015f, 9f, 6.85718f)
                curveTo(9f, 7.49421f, 9.66842f, 7.78895f, 10.3047f, 7.82007f)
                curveTo(10.725f, 7.84061f, 11.2869f, 7.85718f, 12f, 7.85718f)
                curveTo(12.7131f, 7.85718f, 13.275f, 7.84061f, 13.6953f, 7.82007f)
                curveTo(14.3316f, 7.78895f, 15f, 7.49421f, 15f, 6.85718f)
                curveTo(15f, 6.22015f, 14.3316f, 5.92541f, 13.6953f, 5.89429f)
                curveTo(13.275f, 5.87374f, 12.7131f, 5.85718f, 12f, 5.85718f)
                close()
            }
        }.also { _phone = it }

    /** `pie.svg` */
    val Pie: ImageVector
        get() = _pie ?: icon("Pie") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11f, 12f)
                curveTo(11f, 12.5523f, 11.4477f, 13f, 12f, 13f)
                horizontalLineTo(16.4767f)
                curveTo(18.5939f, 13f, 19.6525f, 13f, 20.2135f, 14.0743f)
                curveTo(20.7744f, 15.1485f, 20.3125f, 15.8119f, 19.3886f, 17.1385f)
                curveTo(17.763f, 19.4726f, 15.0602f, 21f, 12f, 21f)
                curveTo(7.02944f, 21f, 3f, 16.9706f, 3f, 12f)
                curveTo(3f, 8.93978f, 4.52746f, 6.23701f, 6.86153f, 4.61147f)
                curveTo(8.18817f, 3.68755f, 8.85149f, 3.22559f, 9.92574f, 3.78655f)
                curveTo(11f, 4.3475f, 11f, 5.4061f, 11f, 7.5233f)
                verticalLineTo(12f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13f, 7.24725f)
                curveTo(13f, 5.47046f, 13f, 4.58207f, 13.8229f, 3.98301f)
                curveTo(13.935f, 3.90141f, 14.159f, 3.78005f, 14.2886f, 3.73073f)
                curveTo(15.2399f, 3.36867f, 15.7964f, 3.73157f, 16.9094f, 4.45736f)
                curveTo(17.9596f, 5.14221f, 18.8578f, 6.04046f, 19.5427f, 7.09067f)
                curveTo(20.2685f, 8.20367f, 20.6314f, 8.76016f, 20.2693f, 9.71145f)
                curveTo(20.22f, 9.84102f, 20.0986f, 10.065f, 20.017f, 10.1771f)
                curveTo(19.418f, 11f, 18.5296f, 11f, 16.7528f, 11f)
                curveTo(15.1064f, 11f, 14.2832f, 11f, 13.7295f, 10.5447f)
                curveTo(13.6295f, 10.4624f, 13.5377f, 10.3706f, 13.4554f, 10.2705f)
                curveTo(13f, 9.71687f, 13f, 8.89366f, 13f, 7.24725f)
                close()
            }
        }.also { _pie = it }

    /** `piggy-bank.svg` */
    val PiggyBank: ImageVector
        get() = _piggybank ?: icon("PiggyBank", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.0908f, 4.4668f)
                curveTo(17.7958f, 4.21474f, 18.441f, 4.85524f, 18.2578f, 5.58106f)
                curveTo(18.0835f, 6.27109f, 17.8653f, 7.13679f, 17.6279f, 8.07617f)
                curveTo(17.6231f, 8.0952f, 17.6272f, 8.1156f, 17.6406f, 8.12989f)
                curveTo(18.0533f, 8.56836f, 18.3874f, 9.08147f, 18.6211f, 9.64649f)
                curveTo(18.7627f, 9.98855f, 19.1298f, 10.1924f, 19.5f, 10.1924f)
                curveTo(20.9479f, 10.1926f, 21.9465f, 11.3419f, 21.9912f, 12.7891f)
                curveTo(21.9968f, 12.9719f, 22f, 13.1674f, 22f, 13.374f)
                curveTo(22f, 13.5804f, 21.9968f, 13.7753f, 21.9912f, 13.958f)
                curveTo(21.9468f, 15.4055f, 20.9481f, 16.5544f, 19.5f, 16.5547f)
                curveTo(19.3229f, 16.5547f, 19.152f, 16.5378f, 18.9893f, 16.5049f)
                curveTo(18.8524f, 16.4772f, 18.7138f, 16.5573f, 18.6787f, 16.6924f)
                curveTo(18.5933f, 17.0236f, 18.4364f, 17.3119f, 18.2285f, 17.5527f)
                curveTo(18.05f, 17.7595f, 17.949f, 18.0345f, 18.0215f, 18.2979f)
                curveTo(18.5139f, 20.0879f, 17.1669f, 21.8559f, 15.3105f, 21.8564f)
                curveTo(14.0447f, 21.8564f, 12.9344f, 21.0105f, 12.5986f, 19.79f)
                lineTo(12.4932f, 19.4111f)
                curveTo(12.3715f, 18.9703f, 11.9661f, 18.6694f, 11.5088f, 18.6738f)
                curveTo(11.3425f, 18.6755f, 11.1729f, 18.6758f, 11f, 18.6758f)
                curveTo(10.8269f, 18.6758f, 10.6567f, 18.6755f, 10.4902f, 18.6738f)
                curveTo(10.0323f, 18.6694f, 9.62697f, 18.9714f, 9.50586f, 19.4131f)
                lineTo(9.40234f, 19.79f)
                curveTo(9.06662f, 21.0104f, 7.95609f, 21.8562f, 6.69043f, 21.8564f)
                curveTo(4.83374f, 21.8563f, 3.48704f, 20.0881f, 3.97949f, 18.2979f)
                curveTo(4.0513f, 18.0345f, 3.94878f, 17.7596f, 3.77051f, 17.5527f)
                curveTo(3.56292f, 17.3118f, 3.40758f, 17.0233f, 3.32227f, 16.6924f)
                curveTo(3.14762f, 16.0147f, 3.00004f, 15.091f, 3f, 13.9043f)
                curveTo(3f, 13.7439f, 3.00272f, 13.5874f, 3.00781f, 13.4365f)
                curveTo(3.09292f, 10.923f, 5.26051f, 9.36118f, 7.77148f, 9.21875f)
                curveTo(8.16278f, 9.19659f, 8.58524f, 9.17829f, 9.03906f, 9.16407f)
                curveTo(9.39561f, 9.15289f, 9.71503f, 8.95175f, 9.92188f, 8.66114f)
                curveTo(10.6762f, 7.60054f, 11.8344f, 6.84682f, 13.1719f, 6.62403f)
                curveTo(13.4501f, 6.57769f, 13.7056f, 6.43852f, 13.9062f, 6.24024f)
                curveTo(14.7249f, 5.43124f, 16.0482f, 4.83963f, 17.0908f, 4.4668f)
                close()
                moveTo(9f, 11.2539f)
                curveTo(8.31464f, 11.2539f, 7.76906f, 11.2704f, 7.35449f, 11.291f)
                curveTo(6.68708f, 11.3242f, 6.00024f, 11.6454f, 6f, 12.3135f)
                curveTo(6f, 12.9818f, 6.68696f, 13.3037f, 7.35449f, 13.3369f)
                curveTo(7.76906f, 13.3575f, 8.31465f, 13.374f, 9f, 13.374f)
                curveTo(9.68535f, 13.374f, 10.2309f, 13.3575f, 10.6455f, 13.3369f)
                curveTo(11.313f, 13.3037f, 12f, 12.9818f, 12f, 12.3135f)
                curveTo(11.9998f, 11.6454f, 11.3129f, 11.3242f, 10.6455f, 11.291f)
                curveTo(10.2309f, 11.2704f, 9.68536f, 11.2539f, 9f, 11.2539f)
                close()
            }
        }.also { _piggybank = it }

    /** `pillar.svg` */
    val Pillar: ImageVector
        get() = _pillar ?: icon("Pillar", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2.42859f)
                curveTo(19.4997f, 2.42859f, 21.4998f, 5.58624f, 21.5f, 8.74402f)
                curveTo(21.5f, 11.9019f, 18f, 11.955f, 18f, 11.955f)
                horizontalLineTo(17.1055f)
                curveTo(16.4951f, 11.955f, 16.0001f, 11.4599f, 16f, 10.8495f)
                curveTo(15.9999f, 10.2973f, 15.5522f, 9.84949f, 15f, 9.84949f)
                curveTo(14.4478f, 9.84949f, 14.0001f, 10.2973f, 14f, 10.8495f)
                curveTo(14.0001f, 12.5644f, 15.3905f, 13.955f, 17.1055f, 13.955f)
                horizontalLineTo(18f)
                verticalLineTo(17.3925f)
                curveTo(18f, 19.3396f, 17.9998f, 20.313f, 17.2441f, 21.1649f)
                curveTo(16.6419f, 21.8438f, 16.0212f, 22.0396f, 15f, 22.1874f)
                verticalLineTo(17.1659f)
                curveTo(14.9999f, 16.6137f, 14.5522f, 16.1659f, 14f, 16.1659f)
                curveTo(13.4478f, 16.1659f, 13.0001f, 16.6137f, 13f, 17.1659f)
                verticalLineTo(22.3983f)
                curveTo(12.6772f, 22.4166f, 12.3435f, 22.4286f, 12f, 22.4286f)
                curveTo(11.6565f, 22.4286f, 11.3228f, 22.4166f, 11f, 22.3983f)
                verticalLineTo(17.1659f)
                curveTo(10.9999f, 16.6137f, 10.5522f, 16.1659f, 10f, 16.1659f)
                curveTo(9.4478f, 16.1659f, 9.00014f, 16.6137f, 9f, 17.1659f)
                verticalLineTo(22.1874f)
                curveTo(7.97875f, 22.0396f, 7.35808f, 21.8438f, 6.75586f, 21.1649f)
                curveTo(6.00021f, 20.313f, 6f, 19.3396f, 6f, 17.3925f)
                verticalLineTo(13.955f)
                horizontalLineTo(6.89453f)
                curveTo(8.60949f, 13.955f, 9.99995f, 12.5644f, 10f, 10.8495f)
                curveTo(9.99986f, 10.2973f, 9.5522f, 9.84949f, 9f, 9.84949f)
                curveTo(8.4478f, 9.84949f, 8.00014f, 10.2973f, 8f, 10.8495f)
                curveTo(7.99995f, 11.4599f, 7.50492f, 11.955f, 6.89453f, 11.955f)
                horizontalLineTo(6f)
                curveTo(6f, 11.955f, 2.5f, 11.9019f, 2.5f, 8.74402f)
                curveTo(2.50015f, 5.58624f, 4.50029f, 2.42859f, 12f, 2.42859f)
                close()
            }
        }.also { _pillar = it }

    /** `placeholder.svg` */
    val Placeholder: ImageVector
        get() = _placeholder ?: icon("Placeholder", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4f, 17.3572f)
                curveTo(4.82843f, 17.3572f, 5.5f, 18.0288f, 5.5f, 18.8572f)
                verticalLineTo(19.3572f)
                horizontalLineTo(6f)
                curveTo(6.82843f, 19.3572f, 7.5f, 20.0288f, 7.5f, 20.8572f)
                curveTo(7.5f, 21.6856f, 6.82843f, 22.3572f, 6f, 22.3572f)
                horizontalLineTo(5f)
                curveTo(3.61929f, 22.3572f, 2.5f, 21.2379f, 2.5f, 19.8572f)
                verticalLineTo(18.8572f)
                curveTo(2.5f, 18.0288f, 3.17157f, 17.3572f, 4f, 17.3572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13f, 19.3572f)
                curveTo(13.8284f, 19.3572f, 14.5f, 20.0288f, 14.5f, 20.8572f)
                curveTo(14.5f, 21.6856f, 13.8284f, 22.3572f, 13f, 22.3572f)
                horizontalLineTo(11f)
                curveTo(10.1716f, 22.3572f, 9.5f, 21.6856f, 9.5f, 20.8572f)
                curveTo(9.5f, 20.0288f, 10.1716f, 19.3572f, 11f, 19.3572f)
                horizontalLineTo(13f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20f, 17.3572f)
                curveTo(20.8284f, 17.3572f, 21.5f, 18.0288f, 21.5f, 18.8572f)
                verticalLineTo(19.8572f)
                curveTo(21.5f, 21.2379f, 20.3807f, 22.3572f, 19f, 22.3572f)
                horizontalLineTo(18f)
                curveTo(17.1716f, 22.3572f, 16.5f, 21.6856f, 16.5f, 20.8572f)
                curveTo(16.5f, 20.0288f, 17.1716f, 19.3572f, 18f, 19.3572f)
                horizontalLineTo(18.5f)
                verticalLineTo(18.8572f)
                curveTo(18.5f, 18.0288f, 19.1716f, 17.3572f, 20f, 17.3572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4f, 10.3572f)
                curveTo(4.82843f, 10.3572f, 5.5f, 11.0288f, 5.5f, 11.8572f)
                verticalLineTo(13.8572f)
                curveTo(5.5f, 14.6856f, 4.82843f, 15.3572f, 4f, 15.3572f)
                curveTo(3.17157f, 15.3572f, 2.5f, 14.6856f, 2.5f, 13.8572f)
                verticalLineTo(11.8572f)
                curveTo(2.5f, 11.0288f, 3.17157f, 10.3572f, 4f, 10.3572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20f, 10.3572f)
                curveTo(20.8284f, 10.3572f, 21.5f, 11.0288f, 21.5f, 11.8572f)
                verticalLineTo(13.8572f)
                curveTo(21.5f, 14.6856f, 20.8284f, 15.3572f, 20f, 15.3572f)
                curveTo(19.1716f, 15.3572f, 18.5f, 14.6856f, 18.5f, 13.8572f)
                verticalLineTo(11.8572f)
                curveTo(18.5f, 11.0288f, 19.1716f, 10.3572f, 20f, 10.3572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6f, 3.35718f)
                curveTo(6.82843f, 3.35718f, 7.5f, 4.02875f, 7.5f, 4.85718f)
                curveTo(7.5f, 5.6856f, 6.82843f, 6.35718f, 6f, 6.35718f)
                horizontalLineTo(5.5f)
                verticalLineTo(6.85718f)
                curveTo(5.5f, 7.6856f, 4.82843f, 8.35718f, 4f, 8.35718f)
                curveTo(3.17157f, 8.35718f, 2.5f, 7.6856f, 2.5f, 6.85718f)
                verticalLineTo(5.85718f)
                curveTo(2.5f, 4.47647f, 3.61929f, 3.35718f, 5f, 3.35718f)
                horizontalLineTo(6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19f, 3.35718f)
                curveTo(20.3807f, 3.35718f, 21.5f, 4.47647f, 21.5f, 5.85718f)
                verticalLineTo(6.85718f)
                curveTo(21.5f, 7.6856f, 20.8284f, 8.35718f, 20f, 8.35718f)
                curveTo(19.1716f, 8.35718f, 18.5f, 7.6856f, 18.5f, 6.85718f)
                verticalLineTo(6.35718f)
                horizontalLineTo(18f)
                curveTo(17.1716f, 6.35718f, 16.5f, 5.6856f, 16.5f, 4.85718f)
                curveTo(16.5f, 4.02875f, 17.1716f, 3.35718f, 18f, 3.35718f)
                horizontalLineTo(19f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13f, 3.35718f)
                curveTo(13.8284f, 3.35718f, 14.5f, 4.02875f, 14.5f, 4.85718f)
                curveTo(14.5f, 5.6856f, 13.8284f, 6.35718f, 13f, 6.35718f)
                horizontalLineTo(11f)
                curveTo(10.1716f, 6.35718f, 9.5f, 5.6856f, 9.5f, 4.85718f)
                curveTo(9.5f, 4.02875f, 10.1716f, 3.35718f, 11f, 3.35718f)
                horizontalLineTo(13f)
                close()
            }
        }.also { _placeholder = it }

    /** `play.svg` */
    val Play: ImageVector
        get() = _play ?: icon("Play") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.5f, 5.5f)
                curveTo(5.5f, 4.572f, 6.014f, 3.721f, 6.834f, 3.288f)
                curveTo(7.654f, 2.856f, 8.646f, 2.913f, 9.412f, 3.436f)
                curveTo(12.579f, 5.603f, 15.745f, 7.77f, 18.912f, 9.937f)
                curveTo(19.593f, 10.403f, 20f, 11.175f, 20f, 12f)
                curveTo(20f, 12.825f, 19.593f, 13.597f, 18.912f, 14.063f)
                curveTo(15.745f, 16.23f, 12.579f, 18.397f, 9.412f, 20.564f)
                curveTo(8.646f, 21.087f, 7.654f, 21.144f, 6.834f, 20.712f)
                curveTo(6.014f, 20.279f, 5.5f, 19.428f, 5.5f, 18.5f)
                curveTo(5.5f, 14.167f, 5.5f, 9.833f, 5.5f, 5.5f)
                close()
            }
        }.also { _play = it }

    /** `playlist.svg` */
    val Playlist: ImageVector
        get() = _playlist ?: icon("Playlist") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.00047f, 11f)
                curveTo(6.00047f, 12.6271f, 5.99927f, 13.9281f, 6.10887f, 14.9473f)
                curveTo(6.21957f, 15.9764f, 6.45519f, 16.8691f, 7.03953f, 17.5996f)
                curveTo(7.64964f, 18.3621f, 8.44289f, 18.7038f, 9.36278f, 18.8584f)
                curveTo(10.2269f, 19.0035f, 11.3158f, 19f, 12.6001f, 19f)
                horizontalLineTo(13.9946f)
                curveTo(13.4452f, 19.2672f, 12.6825f, 19.4732f, 11.646f, 19.751f)
                lineTo(9.56199f, 20.3096f)
                curveTo(7.59687f, 20.8361f, 6.61426f, 21.0995f, 5.7993f, 20.5f)
                curveTo(4.98436f, 19.9005f, 4.65571f, 18.6722f, 3.99754f, 16.2158f)
                curveTo(3.33936f, 13.7595f, 3.00953f, 12.5312f, 3.41551f, 11.6045f)
                curveTo(3.76472f, 10.8075f, 4.54089f, 10.5018f, 6.00145f, 10.0967f)
                curveTo(6.00074f, 10.3859f, 6.00047f, 10.6869f, 6.00047f, 11f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.7998f, 4f)
                curveTo(18.2511f, 4f, 19.4768f, 4.00025f, 20.2383f, 4.95215f)
                curveTo(20.9998f, 5.90406f, 21f, 7.43593f, 21f, 10.5f)
                curveTo(21f, 13.5641f, 20.9998f, 15.0959f, 20.2383f, 16.0479f)
                curveTo(19.4768f, 16.9998f, 18.2511f, 17f, 15.7998f, 17f)
                horizontalLineTo(13.2002f)
                curveTo(10.7489f, 17f, 9.52324f, 16.9998f, 8.76172f, 16.0479f)
                curveTo(8.00024f, 15.0959f, 8f, 13.5641f, 8f, 10.5f)
                curveTo(8f, 7.43593f, 8.00024f, 5.90406f, 8.76172f, 4.95215f)
                curveTo(9.52324f, 4.00025f, 10.7489f, 4f, 13.2002f, 4f)
                horizontalLineTo(15.7998f)
                close()
                moveTo(15.0234f, 8.76367f)
                curveTo(13.6772f, 7.97837f, 13.0039f, 7.58572f, 12.502f, 7.87402f)
                curveTo(12.0001f, 8.16234f, 12f, 8.94151f, 12f, 10.5f)
                curveTo(12f, 12.0585f, 12.0001f, 12.8377f, 12.502f, 13.126f)
                curveTo(13.0039f, 13.4143f, 13.6772f, 13.0216f, 15.0234f, 12.2363f)
                curveTo(16.3514f, 11.4617f, 17.0156f, 11.0743f, 17.0156f, 10.5f)
                curveTo(17.0156f, 9.92566f, 16.3514f, 9.53831f, 15.0234f, 8.76367f)
                close()
            }
        }.also { _playlist = it }

    /** `plus.svg` */
    val Plus: ImageVector
        get() = _plus ?: icon("Plus") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 3.00046f)
                curveTo(16.9706f, 3.00046f, 21f, 7.02989f, 21f, 12.0005f)
                curveTo(20.9998f, 16.9708f, 16.9704f, 21.0005f, 12f, 21.0005f)
                curveTo(7.02959f, 21.0005f, 3.00024f, 16.9708f, 3f, 12.0005f)
                curveTo(3f, 7.02989f, 7.02944f, 3.00046f, 12f, 3.00046f)
                close()
                moveTo(11.9824f, 7.01706f)
                curveTo(11.4647f, 7.01706f, 11.0385f, 7.41125f, 10.9873f, 7.9155f)
                lineTo(10.9824f, 8.01706f)
                verticalLineTo(11.0005f)
                horizontalLineTo(8f)
                curveTo(7.44772f, 11.0005f, 7f, 11.4482f, 7f, 12.0005f)
                curveTo(7.00024f, 12.5525f, 7.44787f, 13.0005f, 8f, 13.0005f)
                horizontalLineTo(10.9824f)
                verticalLineTo(15.9819f)
                curveTo(10.9824f, 16.5342f, 11.4301f, 16.9819f, 11.9824f, 16.9819f)
                curveTo(12.5346f, 16.9818f, 12.9824f, 16.5341f, 12.9824f, 15.9819f)
                verticalLineTo(13.0005f)
                horizontalLineTo(15.9648f)
                lineTo(16.0664f, 12.9956f)
                curveTo(16.5707f, 12.9445f, 16.9646f, 12.5181f, 16.9648f, 12.0005f)
                curveTo(16.9648f, 11.4826f, 16.5708f, 11.0564f, 16.0664f, 11.0053f)
                lineTo(15.9648f, 11.0005f)
                horizontalLineTo(12.9824f)
                verticalLineTo(8.01706f)
                lineTo(12.9775f, 7.9155f)
                curveTo(12.9263f, 7.41129f, 12.5001f, 7.01715f, 11.9824f, 7.01706f)
                close()
            }
        }.also { _plus = it }

    /** `private_papillon-app.svg` */
    val PrivatePapillonApp: ImageVector
        get() = _privatepapillonapp ?: icon("PrivatePapillonApp") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.8548f, 8.5256f, 20.8819f, 8.87775f, 20.9074f, 9.25012f)
                lineTo(20.8351f, 9.21985f)
                lineTo(20.7189f, 9.18176f)
                curveTo(20.1433f, 9.01753f, 19.6089f, 9.22131f, 19.2375f, 9.45422f)
                curveTo(18.8314f, 9.7089f, 18.4572f, 10.0927f, 18.1213f, 10.5284f)
                curveTo(17.944f, 10.7584f, 17.7671f, 11.0161f, 17.593f, 11.299f)
                curveTo(17.2152f, 10.4032f, 16.6581f, 9.42107f, 15.8703f, 8.46594f)
                curveTo(14.8019f, 7.17081f, 13.5838f, 6.1471f, 12.4426f, 5.55969f)
                curveTo(11.874f, 5.26707f, 11.2778f, 5.05905f, 10.6994f, 5.01086f)
                curveTo(10.1135f, 4.96218f, 9.47583f, 5.07593f, 8.96014f, 5.51575f)
                curveTo(8.44968f, 5.95145f, 8.22423f, 6.57475f, 8.14667f, 7.15833f)
                curveTo(8.06791f, 7.75131f, 8.12424f, 8.40939f, 8.27557f, 9.07141f)
                curveTo(8.34788f, 9.38762f, 8.44464f, 9.7139f, 8.56366f, 10.045f)
                curveTo(8.26667f, 10.0824f, 7.98173f, 10.1325f, 7.71307f, 10.1964f)
                curveTo(7.09135f, 10.3444f, 6.50395f, 10.5752f, 6.03241f, 10.9152f)
                curveTo(5.55529f, 11.2593f, 5.14648f, 11.7569f, 5.03143f, 12.42f)
                curveTo(4.91665f, 13.0823f, 5.13255f, 13.6898f, 5.46307f, 14.1759f)
                curveTo(5.79024f, 14.6569f, 6.26329f, 15.076f, 6.79706f, 15.4308f)
                curveTo(7.8675f, 16.1423f, 9.34918f, 16.7049f, 10.9894f, 16.9991f)
                curveTo(12.6639f, 17.2994f, 14.2586f, 17.1437f, 15.4846f, 16.7931f)
                curveTo(15.336f, 17.4708f, 15.2321f, 18.1167f, 15.1808f, 18.6974f)
                curveTo(15.1249f, 19.3317f, 15.1249f, 19.9428f, 15.2209f, 20.4503f)
                curveTo(15.2462f, 20.5839f, 15.2812f, 20.7234f, 15.3293f, 20.8624f)
                curveTo(14.3746f, 20.9441f, 13.2671f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.9943f, 11.4132f)
                curveTo(20.0034f, 11.5888f, 20.0024f, 11.8044f, 19.9836f, 12.0607f)
                curveTo(19.9128f, 13.0265f, 19.6222f, 14.3497f, 19.1096f, 15.7823f)
                curveTo(18.5969f, 17.2152f, 17.983f, 18.4176f, 17.4279f, 19.2023f)
                curveTo(17.3272f, 19.3447f, 17.2308f, 19.4655f, 17.1437f, 19.5695f)
                curveTo(17.1412f, 19.372f, 17.1495f, 19.1395f, 17.173f, 18.8732f)
                curveTo(17.2649f, 17.8322f, 17.5636f, 16.4685f, 18.0392f, 15.0978f)
                curveTo(18.0587f, 15.053f, 18.0764f, 15.0065f, 18.092f, 14.9581f)
                curveTo(18.1304f, 14.8743f, 18.1567f, 14.7904f, 18.1779f, 14.712f)
                curveTo(18.67f, 13.3885f, 19.2186f, 12.3805f, 19.7053f, 11.7491f)
                curveTo(19.8105f, 11.6127f, 19.9082f, 11.5026f, 19.9943f, 11.4132f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.50018f, 11.9757f)
                curveTo(9.76295f, 12.4022f, 10.0611f, 12.8232f, 10.3947f, 13.2277f)
                curveTo(11.0882f, 14.0683f, 11.8878f, 14.7041f, 12.7033f, 15.1544f)
                curveTo(12.2652f, 15.1494f, 11.8079f, 15.1138f, 11.343f, 15.0304f)
                curveTo(9.90717f, 14.7729f, 8.69793f, 14.2921f, 7.90448f, 13.7648f)
                curveTo(7.50648f, 13.5002f, 7.25344f, 13.2509f, 7.11737f, 13.0509f)
                curveTo(6.98549f, 12.8569f, 6.99977f, 12.7699f, 7.00116f, 12.7618f)
                curveTo(7.0022f, 12.7559f, 7.01554f, 12.672f, 7.20233f, 12.5372f)
                curveTo(7.39492f, 12.3984f, 7.71415f, 12.2526f, 8.17596f, 12.1427f)
                curveTo(8.55807f, 12.0518f, 9.0056f, 11.9946f, 9.50018f, 11.9757f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.1691f, 12.2189f)
                curveTo(13.4558f, 12.4875f, 14.5386f, 12.9299f, 15.2687f, 13.4152f)
                curveTo(15.5802f, 13.6222f, 15.8022f, 13.8212f, 15.9494f, 13.9933f)
                curveTo(15.6398f, 14.0195f, 15.243f, 13.9878f, 14.7932f, 13.8654f)
                curveTo(13.9507f, 13.6359f, 12.9918f, 13.1112f, 12.1691f, 12.2189f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.5334f, 7.00403f)
                curveTo(10.7663f, 7.02344f, 11.1031f, 7.11957f, 11.5275f, 7.33801f)
                curveTo(12.373f, 7.77324f, 13.388f, 8.59972f, 14.3273f, 9.7384f)
                curveTo(14.7166f, 10.2103f, 15.0343f, 10.6888f, 15.2941f, 11.1495f)
                curveTo(14.3909f, 10.7246f, 13.3264f, 10.3868f, 12.1838f, 10.1818f)
                curveTo(11.6842f, 10.0922f, 11.1892f, 10.0335f, 10.7082f, 10.0001f)
                curveTo(10.4863f, 9.51935f, 10.3235f, 9.05357f, 10.2258f, 8.6261f)
                curveTo(10.1109f, 8.12364f, 10.0903f, 7.71427f, 10.1291f, 7.422f)
                curveTo(10.1692f, 7.12008f, 10.258f, 7.03723f, 10.258f, 7.03723f)
                curveTo(10.2619f, 7.03391f, 10.2742f, 7.02407f, 10.3098f, 7.01477f)
                curveTo(10.3495f, 7.0044f, 10.4212f, 6.99471f, 10.5334f, 7.00403f)
                close()
            }
        }.also { _privatepapillonapp = it }

    /** `private_papillon-icon.svg` */
    val PrivatePapillonIcon: ImageVector
        get() = _privatepapillonicon ?: icon("PrivatePapillonIcon") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.00683f, 3.01079f)
                curveTo(9.61243f, 3.06116f, 10.239f, 3.28017f, 10.8408f, 3.58989f)
                curveTo(12.0484f, 4.21134f, 13.3411f, 5.29645f, 14.4766f, 6.6729f)
                curveTo(15.3482f, 7.72967f, 15.9559f, 8.81594f, 16.3564f, 9.7979f)
                curveTo(16.5627f, 9.45448f, 16.7712f, 9.14393f, 16.9814f, 8.87114f)
                curveTo(17.3373f, 8.4095f, 17.7313f, 8.00619f, 18.1553f, 7.74028f)
                curveTo(18.5436f, 7.49685f, 19.0936f, 7.28975f, 19.6826f, 7.45805f)
                lineTo(19.8008f, 7.49712f)
                lineTo(19.9277f, 7.55083f)
                curveTo(20.5391f, 7.84137f, 20.7835f, 8.45841f, 20.8857f, 8.88579f)
                curveTo(21.0063f, 9.38957f, 21.0223f, 9.99066f, 20.9766f, 10.6153f)
                curveTo(20.884f, 11.879f, 20.5211f, 13.4781f, 19.9297f, 15.1309f)
                curveTo(19.3384f, 16.7835f, 18.6056f, 18.2465f, 17.877f, 19.2764f)
                curveTo(17.517f, 19.7852f, 17.123f, 20.2373f, 16.709f, 20.5469f)
                curveTo(16.3328f, 20.8282f, 15.6908f, 21.1705f, 14.9795f, 20.9073f)
                curveTo(14.5881f, 20.7624f, 14.3367f, 20.4768f, 14.1846f, 20.2129f)
                curveTo(14.0355f, 19.9543f, 13.9517f, 19.6677f, 13.9014f, 19.4014f)
                curveTo(13.8006f, 18.8686f, 13.7999f, 18.2237f, 13.8594f, 17.5498f)
                curveTo(13.9165f, 16.9026f, 14.0341f, 16.178f, 14.2051f, 15.418f)
                curveTo(14.1903f, 15.4224f, 14.176f, 15.4283f, 14.1611f, 15.4327f)
                curveTo(12.8545f, 15.8167f, 11.1378f, 15.9896f, 9.33398f, 15.6661f)
                curveTo(7.59099f, 15.3534f, 6.01935f, 14.7568f, 4.88672f, 14.004f)
                curveTo(4.32183f, 13.6284f, 3.82501f, 13.1865f, 3.48242f, 12.6827f)
                curveTo(3.13658f, 12.1739f, 2.91358f, 11.5439f, 3.03223f, 10.8594f)
                curveTo(3.15116f, 10.1737f, 3.57476f, 9.65606f, 4.07422f, 9.29594f)
                curveTo(4.56788f, 8.94015f, 5.18503f, 8.69756f, 5.84277f, 8.54106f)
                curveTo(6.15175f, 8.46755f, 6.48063f, 8.41043f, 6.82519f, 8.37016f)
                curveTo(6.68591f, 7.9926f, 6.57437f, 7.62118f, 6.49219f, 7.26176f)
                curveTo(6.3319f, 6.56075f, 6.27275f, 5.86682f, 6.35547f, 5.24419f)
                curveTo(6.43695f, 4.63109f, 6.67267f, 3.98449f, 7.20019f, 3.53422f)
                curveTo(7.733f, 3.0796f, 8.3938f, 2.95984f, 9.00683f, 3.01079f)
                close()
                moveTo(18.9805f, 9.62602f)
                curveTo(18.8622f, 9.73726f, 18.7218f, 9.88899f, 18.5654f, 10.0918f)
                curveTo(18.0399f, 10.7736f, 17.4512f, 11.8586f, 16.9238f, 13.2793f)
                curveTo(16.9015f, 13.3612f, 16.8744f, 13.4484f, 16.834f, 13.5352f)
                curveTo(16.8191f, 13.5813f, 16.8026f, 13.6259f, 16.7842f, 13.669f)
                curveTo(16.2726f, 15.1399f, 15.9504f, 16.6054f, 15.8516f, 17.7256f)
                curveTo(15.8193f, 18.0915f, 15.815f, 18.3994f, 15.8271f, 18.6465f)
                curveTo(15.9511f, 18.5099f, 16.0917f, 18.3366f, 16.2441f, 18.1211f)
                curveTo(16.8406f, 17.278f, 17.4976f, 15.9894f, 18.0459f, 14.4571f)
                curveTo(18.5941f, 12.925f, 18.9054f, 11.5075f, 18.9814f, 10.4698f)
                curveTo(19.007f, 10.1208f, 19.0009f, 9.8401f, 18.9805f, 9.62602f)
                close()
                moveTo(7.76953f, 10.3067f)
                curveTo(7.22249f, 10.3254f, 6.72782f, 10.3859f, 6.30566f, 10.4864f)
                curveTo(5.80741f, 10.6049f, 5.45794f, 10.7641f, 5.24316f, 10.919f)
                curveTo(5.03443f, 11.0696f, 5.00784f, 11.1729f, 5.00293f, 11.2012f)
                curveTo(4.99782f, 11.2307f, 4.9886f, 11.3408f, 5.13672f, 11.5586f)
                curveTo(5.28822f, 11.7813f, 5.56516f, 12.0528f, 5.99414f, 12.3379f)
                curveTo(6.84973f, 12.9067f, 8.14901f, 13.4214f, 9.6875f, 13.6973f)
                curveTo(10.2831f, 13.8041f, 10.8663f, 13.8412f, 11.418f, 13.8311f)
                curveTo(10.4742f, 13.3505f, 9.54031f, 12.6381f, 8.73926f, 11.667f)
                curveTo(8.37671f, 11.2275f, 8.05303f, 10.7702f, 7.76953f, 10.3067f)
                close()
                moveTo(10.3965f, 10.5274f)
                curveTo(11.3115f, 11.581f, 12.4049f, 12.1935f, 13.3623f, 12.4541f)
                curveTo(13.862f, 12.5902f, 14.3031f, 12.6251f, 14.6465f, 12.5918f)
                curveTo(14.6783f, 12.5888f, 14.7082f, 12.5812f, 14.7373f, 12.5772f)
                curveTo(14.579f, 12.3661f, 14.3162f, 12.1144f, 13.9238f, 11.8536f)
                curveTo(13.0992f, 11.3055f, 11.8622f, 10.8098f, 10.3965f, 10.5274f)
                close()
                moveTo(8.84082f, 5.00395f)
                curveTo(8.58841f, 4.983f, 8.51126f, 5.04443f, 8.49805f, 5.05571f)
                curveTo(8.47904f, 5.07208f, 8.38179f, 5.17753f, 8.33789f, 5.50786f)
                curveTo(8.2952f, 5.82961f, 8.31864f, 6.27422f, 8.44238f, 6.81547f)
                curveTo(8.5502f, 7.28704f, 8.73106f, 7.8012f, 8.97851f, 8.3311f)
                curveTo(9.50126f, 8.36584f, 10.0397f, 8.42781f, 10.584f, 8.52544f)
                curveTo(11.8774f, 8.75744f, 13.076f, 9.14703f, 14.0713f, 9.63969f)
                curveTo(13.7758f, 9.08961f, 13.4023f, 8.5136f, 12.9336f, 7.94536f)
                curveTo(11.9272f, 6.7253f, 10.8376f, 5.83745f, 9.92578f, 5.36821f)
                curveTo(9.46804f, 5.13264f, 9.10081f, 5.02556f, 8.84082f, 5.00395f)
                close()
            }
        }.also { _privatepapillonicon = it }

    /** `pronote.svg` */
    val Pronote: ImageVector
        get() = _pronote ?: icon("Pronote", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.114f, 11.8005f)
                curveTo(13.5315f, 9.08835f, 16.9246f, 7.87965f, 19.9558f, 9.07f)
                lineTo(20.447f, 9.26629f)
                horizontalLineTo(20.4344f)
                curveTo(20.8822f, 9.44422f, 21.1158f, 9.9286f, 20.9441f, 10.3581f)
                lineTo(20.6433f, 11.0944f)
                curveTo(19.6984f, 13.4077f, 17.5016f, 14.9851f, 14.949f, 15.2429f)
                curveTo(14.9445f, 15.2433f, 14.7f, 15.2676f, 14.323f, 15.2858f)
                horizontalLineTo(14.0896f)
                curveTo(14.2613f, 15.4453f, 14.4212f, 15.6165f, 14.5623f, 15.8005f)
                curveTo(15.5072f, 17.0093f, 15.7408f, 18.5871f, 15.1824f, 19.9616f)
                lineTo(15.0291f, 20.3356f)
                curveTo(14.845f, 20.8019f, 14.2926f, 21.0286f, 13.7957f, 20.8386f)
                lineTo(13.4148f, 20.6911f)
                curveTo(11.7767f, 20.0468f, 10.6661f, 18.5745f, 10.531f, 16.9118f)
                curveTo(10.531f, 16.9118f, 10.2734f, 14.8684f, 12.114f, 11.8005f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.8865f, 4.16082f)
                curveTo(6.06445f, 3.73744f, 6.57361f, 3.54748f, 7.01541f, 3.74383f)
                lineTo(7.49978f, 3.95184f)
                curveTo(10.4942f, 5.23428f, 12.0531f, 8.48099f, 11.1511f, 11.4079f)
                curveTo(10.3043f, 14.8867f, 8.67849f, 16.1511f, 8.67849f, 16.1511f)
                curveTo(7.4206f, 17.2371f, 5.58521f, 17.5007f, 3.97146f, 16.8073f)
                lineTo(3.59744f, 16.6481f)
                horizontalLineTo(3.59158f)
                curveTo(3.10685f, 16.4334f, 2.87378f, 15.8869f, 3.07009f, 15.4206f)
                lineTo(3.22341f, 15.0466f)
                curveTo(3.79405f, 13.6721f, 5.07017f, 12.7205f, 6.58572f, 12.5241f)
                curveTo(6.81874f, 12.4934f, 7.05192f, 12.4809f, 7.28494f, 12.487f)
                lineTo(7.1199f, 12.322f)
                curveTo(6.8676f, 12.0456f, 6.70945f, 11.8571f, 6.70291f, 11.8493f)
                curveTo(5.07071f, 9.86735f, 4.6165f, 7.20431f, 5.57986f, 4.89715f)
                lineTo(5.8865f, 4.16082f)
                close()
            }
        }.also { _pronote = it }

    /** `qr-code.svg` */
    val QrCode: ImageVector
        get() = _qrcode ?: icon("QrCode") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(6.5f, 13f)
                curveTo(6.8773f, 13f, 7.22638f, 13.0091f, 7.54785f, 13.0254f)
                curveTo(9.46115f, 13.1221f, 10.8779f, 14.5389f, 10.9746f, 16.4521f)
                curveTo(10.9909f, 16.7736f, 11f, 17.1227f, 11f, 17.5f)
                curveTo(11f, 17.8773f, 10.9909f, 18.2264f, 10.9746f, 18.5479f)
                curveTo(10.8779f, 20.4611f, 9.46115f, 21.8779f, 7.54785f, 21.9746f)
                curveTo(7.22638f, 21.9909f, 6.8773f, 22f, 6.5f, 22f)
                curveTo(6.1227f, 22f, 5.77362f, 21.9909f, 5.45215f, 21.9746f)
                curveTo(3.53885f, 21.8779f, 2.12206f, 20.4612f, 2.02539f, 18.5479f)
                curveTo(2.00915f, 18.2264f, 2f, 17.8773f, 2f, 17.5f)
                curveTo(2f, 17.1227f, 2.00915f, 16.7736f, 2.02539f, 16.4521f)
                curveTo(2.12206f, 14.5388f, 3.53885f, 13.1221f, 5.45215f, 13.0254f)
                curveTo(5.77362f, 13.0091f, 6.1227f, 13f, 6.5f, 13f)
                close()
                moveTo(6.43652f, 16f)
                curveTo(5.61552f, 16.007f, 5.00702f, 16.6155f, 5f, 17.4365f)
                verticalLineTo(17.5635f)
                curveTo(5.00702f, 18.3845f, 5.61552f, 18.993f, 6.43652f, 19f)
                horizontalLineTo(6.56348f)
                curveTo(7.38448f, 18.993f, 7.99298f, 18.3845f, 8f, 17.5635f)
                verticalLineTo(17.4365f)
                curveTo(7.99298f, 16.6155f, 7.38448f, 16.007f, 6.56348f, 16f)
                horizontalLineTo(6.43652f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.4287f, 19.0068f)
                curveTo(16.2992f, 19.037f, 17f, 19.6289f, 17f, 20.5f)
                curveTo(17f, 21.3711f, 16.2992f, 21.963f, 15.4287f, 21.9932f)
                curveTo(15.2962f, 21.9977f, 15.1533f, 22f, 15f, 22f)
                curveTo(14.8467f, 22f, 14.7038f, 21.9977f, 14.5713f, 21.9932f)
                curveTo(13.7008f, 21.963f, 13f, 21.3711f, 13f, 20.5f)
                curveTo(13f, 19.6289f, 13.7008f, 19.037f, 14.5713f, 19.0068f)
                curveTo(14.7038f, 19.0023f, 14.8467f, 19f, 15f, 19f)
                curveTo(15.1533f, 19f, 15.2962f, 19.0023f, 15.4287f, 19.0068f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.4287f, 19.0068f)
                curveTo(21.2992f, 19.037f, 22f, 19.6289f, 22f, 20.5f)
                curveTo(22f, 21.3711f, 21.2992f, 21.963f, 20.4287f, 21.9932f)
                curveTo(20.2962f, 21.9977f, 20.1533f, 22f, 20f, 22f)
                curveTo(19.8467f, 22f, 19.7038f, 21.9977f, 19.5713f, 21.9932f)
                curveTo(18.7008f, 21.963f, 18f, 21.3711f, 18f, 20.5f)
                curveTo(18f, 19.6289f, 18.7008f, 19.037f, 19.5713f, 19.0068f)
                curveTo(19.7038f, 19.0023f, 19.8467f, 19f, 20f, 19f)
                curveTo(20.1533f, 19f, 20.2962f, 19.0023f, 20.4287f, 19.0068f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.5f, 13f)
                curveTo(18.5696f, 13f, 19.4125f, 13.0248f, 20.043f, 13.0557f)
                curveTo(20.9974f, 13.1023f, 22f, 13.5445f, 22f, 14.5f)
                curveTo(22f, 15.4555f, 20.9974f, 15.8977f, 20.043f, 15.9443f)
                curveTo(19.4125f, 15.9752f, 18.5696f, 16f, 17.5f, 16f)
                curveTo(16.4304f, 16f, 15.5875f, 15.9752f, 14.957f, 15.9443f)
                curveTo(14.0026f, 15.8977f, 13f, 15.4555f, 13f, 14.5f)
                curveTo(13f, 13.5445f, 14.0026f, 13.1023f, 14.957f, 13.0557f)
                curveTo(15.5875f, 13.0248f, 16.4304f, 13f, 17.5f, 13f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(6.5f, 2f)
                curveTo(6.8773f, 2f, 7.22638f, 2.00915f, 7.54785f, 2.02539f)
                curveTo(9.46115f, 2.12206f, 10.8779f, 3.53885f, 10.9746f, 5.45215f)
                curveTo(10.9909f, 5.77362f, 11f, 6.1227f, 11f, 6.5f)
                curveTo(11f, 6.8773f, 10.9909f, 7.22638f, 10.9746f, 7.54785f)
                curveTo(10.8779f, 9.46115f, 9.46115f, 10.8779f, 7.54785f, 10.9746f)
                curveTo(7.22638f, 10.9909f, 6.8773f, 11f, 6.5f, 11f)
                curveTo(6.1227f, 11f, 5.77362f, 10.9909f, 5.45215f, 10.9746f)
                curveTo(3.53885f, 10.8779f, 2.12206f, 9.46115f, 2.02539f, 7.54785f)
                curveTo(2.00915f, 7.22638f, 2f, 6.8773f, 2f, 6.5f)
                curveTo(2f, 6.1227f, 2.00915f, 5.77362f, 2.02539f, 5.45215f)
                curveTo(2.12206f, 3.53885f, 3.53885f, 2.12206f, 5.45215f, 2.02539f)
                curveTo(5.77362f, 2.00915f, 6.1227f, 2f, 6.5f, 2f)
                close()
                moveTo(6.43652f, 5f)
                curveTo(5.61552f, 5.00702f, 5.00702f, 5.61552f, 5f, 6.43652f)
                verticalLineTo(6.56348f)
                curveTo(5.00702f, 7.38448f, 5.61552f, 7.99298f, 6.43652f, 8f)
                horizontalLineTo(6.56348f)
                curveTo(7.38448f, 7.99298f, 7.99298f, 7.38448f, 8f, 6.56348f)
                verticalLineTo(6.43652f)
                curveTo(7.99298f, 5.61552f, 7.38448f, 5.00702f, 6.56348f, 5f)
                horizontalLineTo(6.43652f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(17.5f, 2f)
                curveTo(17.8773f, 2f, 18.2264f, 2.00915f, 18.5479f, 2.02539f)
                curveTo(20.4611f, 2.12206f, 21.8779f, 3.53885f, 21.9746f, 5.45215f)
                curveTo(21.9909f, 5.77362f, 22f, 6.1227f, 22f, 6.5f)
                curveTo(22f, 6.8773f, 21.9909f, 7.22638f, 21.9746f, 7.54785f)
                curveTo(21.8779f, 9.46115f, 20.4611f, 10.8779f, 18.5479f, 10.9746f)
                curveTo(18.2264f, 10.9909f, 17.8773f, 11f, 17.5f, 11f)
                curveTo(17.1227f, 11f, 16.7736f, 10.9909f, 16.4521f, 10.9746f)
                curveTo(14.5388f, 10.8779f, 13.1221f, 9.46115f, 13.0254f, 7.54785f)
                curveTo(13.0091f, 7.22638f, 13f, 6.8773f, 13f, 6.5f)
                curveTo(13f, 6.1227f, 13.0091f, 5.77362f, 13.0254f, 5.45215f)
                curveTo(13.1221f, 3.53885f, 14.5388f, 2.12206f, 16.4521f, 2.02539f)
                curveTo(16.7736f, 2.00915f, 17.1227f, 2f, 17.5f, 2f)
                close()
                moveTo(17.4365f, 5f)
                curveTo(16.6155f, 5.00702f, 16.007f, 5.61552f, 16f, 6.43652f)
                verticalLineTo(6.56348f)
                curveTo(16.007f, 7.38448f, 16.6155f, 7.99298f, 17.4365f, 8f)
                horizontalLineTo(17.5635f)
                curveTo(18.3845f, 7.99298f, 18.993f, 7.38448f, 19f, 6.56348f)
                verticalLineTo(6.43652f)
                curveTo(18.993f, 5.61552f, 18.3845f, 5.00702f, 17.5635f, 5f)
                horizontalLineTo(17.4365f)
                close()
            }
        }.also { _qrcode = it }

    /** `screen-sharing.svg` */
    val ScreenSharing: ImageVector
        get() = _screensharing ?: icon("ScreenSharing") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15f, 5f)
                curveTo(17.8284f, 5f, 19.2424f, 5.00023f, 20.1211f, 5.87891f)
                curveTo(20.9998f, 6.75759f, 21f, 8.17157f, 21f, 11f)
                verticalLineTo(13f)
                curveTo(21f, 15.8284f, 20.9998f, 17.2424f, 20.1211f, 18.1211f)
                curveTo(19.2424f, 18.9998f, 17.8284f, 19f, 15f, 19f)
                horizontalLineTo(9f)
                curveTo(6.17157f, 19f, 4.75759f, 18.9998f, 3.87891f, 18.1211f)
                curveTo(3.00023f, 17.2424f, 3f, 15.8284f, 3f, 13f)
                verticalLineTo(11f)
                curveTo(3f, 8.17157f, 3.00023f, 6.75759f, 3.87891f, 5.87891f)
                curveTo(4.75759f, 5.00023f, 6.17157f, 5f, 9f, 5f)
                horizontalLineTo(15f)
                close()
                moveTo(12.5303f, 8.21973f)
                curveTo(12.2374f, 7.92694f, 11.7626f, 7.92698f, 11.4697f, 8.21973f)
                lineTo(8.28809f, 11.4014f)
                curveTo(7.99521f, 11.6942f, 7.99526f, 12.169f, 8.28809f, 12.4619f)
                curveTo(8.58099f, 12.7547f, 9.05577f, 12.7548f, 9.34863f, 12.4619f)
                lineTo(11.1445f, 10.666f)
                curveTo(11.0779f, 12.0257f, 11.011f, 13.3855f, 10.9443f, 14.7451f)
                curveTo(10.9402f, 14.8299f, 10.9358f, 14.9152f, 10.9316f, 15f)
                curveTo(10.9185f, 15.265f, 11.0127f, 15.5195f, 11.2002f, 15.707f)
                curveTo(11.3874f, 15.8944f, 11.6534f, 15.9999f, 11.9316f, 16f)
                curveTo(12.21f, 16f, 12.4758f, 15.8944f, 12.6631f, 15.707f)
                curveTo(12.8507f, 15.5195f, 12.9448f, 15.2652f, 12.9316f, 15f)
                curveTo(12.9275f, 14.9152f, 12.9231f, 14.8299f, 12.9189f, 14.7451f)
                curveTo(12.8499f, 13.3378f, 12.7819f, 11.9298f, 12.7129f, 10.5225f)
                lineTo(14.6514f, 12.4619f)
                curveTo(14.9442f, 12.7548f, 15.419f, 12.7547f, 15.7119f, 12.4619f)
                curveTo(16.0047f, 12.169f, 16.0048f, 11.6942f, 15.7119f, 11.4014f)
                lineTo(12.5303f, 8.21973f)
                close()
            }
        }.also { _screensharing = it }

    /** `search.svg` */
    val Search: ImageVector
        get() = _search ?: icon("Search") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(10f, 3f)
                curveTo(13.866f, 3f, 17f, 6.13401f, 17f, 10f)
                curveTo(17f, 11.591f, 16.4674f, 13.0568f, 15.5732f, 14.2324f)
                lineTo(19.6514f, 17.7803f)
                curveTo(20.9315f, 18.8943f, 20.1433f, 21f, 18.4463f, 21f)
                curveTo(17.8908f, 20.9999f, 17.3649f, 20.7481f, 17.0166f, 20.3154f)
                lineTo(13.5625f, 16.0244f)
                curveTo(12.5186f, 16.643f, 11.3013f, 17f, 10f, 17f)
                curveTo(6.13401f, 17f, 3f, 13.866f, 3f, 10f)
                curveTo(3f, 6.13401f, 6.13401f, 3f, 10f, 3f)
                close()
                moveTo(10f, 6f)
                curveTo(7.79086f, 6f, 6f, 7.79086f, 6f, 10f)
                curveTo(6f, 12.2091f, 7.79086f, 14f, 10f, 14f)
                curveTo(12.2091f, 14f, 14f, 12.2091f, 14f, 10f)
                curveTo(14f, 7.79086f, 12.2091f, 6f, 10f, 6f)
                close()
            }
        }.also { _search = it }

    /** `sidebar.svg` */
    val Sidebar: ImageVector
        get() = _sidebar ?: icon("Sidebar") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(20f, 12f)
                curveTo(20f, 10.1259f, 19.8259f, 8.69978f, 19.6309f, 7.68945f)
                curveTo(19.5029f, 7.02654f, 18.977f, 6.49602f, 18.1328f, 6.37695f)
                curveTo(16.7726f, 6.18513f, 14.7471f, 6f, 12f, 6f)
                curveTo(9.25289f, 6f, 7.22743f, 6.18513f, 5.86719f, 6.37695f)
                curveTo(5.023f, 6.49602f, 4.49711f, 7.02653f, 4.36914f, 7.68945f)
                curveTo(4.17413f, 8.69978f, 4f, 10.1259f, 4f, 12f)
                curveTo(4f, 13.8741f, 4.17413f, 15.3002f, 4.36914f, 16.3105f)
                curveTo(4.49711f, 16.9735f, 5.023f, 17.504f, 5.86719f, 17.623f)
                curveTo(7.22743f, 17.8149f, 9.25289f, 18f, 12f, 18f)
                verticalLineTo(20f)
                curveTo(9.16223f, 20f, 7.04276f, 19.8079f, 5.58691f, 19.6025f)
                curveTo(4.08652f, 19.3907f, 2.87185f, 18.4109f, 2.47363f, 16.9814f)
                lineTo(2.40527f, 16.6904f)
                curveTo(2.21309f, 15.6949f, 2.04734f, 14.3807f, 2.00879f, 12.7285f)
                lineTo(2f, 12f)
                curveTo(2f, 10.0009f, 2.18565f, 8.4473f, 2.40527f, 7.30957f)
                curveTo(2.6926f, 5.82196f, 3.83123f, 4.76193f, 5.29102f, 4.44922f)
                lineTo(5.58691f, 4.39746f)
                curveTo(7.04276f, 4.19213f, 9.16223f, 4f, 12f, 4f)
                curveTo(14.8378f, 4f, 16.9572f, 4.19213f, 18.4131f, 4.39746f)
                curveTo(20.0132f, 4.62335f, 21.2883f, 5.72289f, 21.5947f, 7.30957f)
                curveTo(21.8144f, 8.4473f, 22f, 10.0009f, 22f, 12f)
                lineTo(21.9912f, 12.7285f)
                curveTo(21.9527f, 14.3807f, 21.7869f, 15.6949f, 21.5947f, 16.6904f)
                lineTo(21.5264f, 16.9814f)
                curveTo(21.1281f, 18.4109f, 19.9135f, 19.3907f, 18.4131f, 19.6025f)
                lineTo(17.8359f, 19.6787f)
                curveTo(16.4162f, 19.853f, 14.4833f, 20f, 12f, 20f)
                verticalLineTo(18f)
                curveTo(14.7471f, 18f, 16.7726f, 17.8149f, 18.1328f, 17.623f)
                curveTo(18.977f, 17.504f, 19.5029f, 16.9735f, 19.6309f, 16.3105f)
                curveTo(19.8259f, 15.3002f, 20f, 13.8741f, 20f, 12f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6f, 12f)
                curveTo(6f, 13.278f, 6.07593f, 14.1916f, 6.14839f, 14.7724f)
                curveTo(6.21158f, 15.2789f, 6.52402f, 15.7099f, 7.01913f, 15.834f)
                curveTo(7.37599f, 15.9235f, 7.86631f, 16f, 8.5f, 16f)
                curveTo(9.13369f, 16f, 9.62401f, 15.9235f, 9.98088f, 15.834f)
                curveTo(10.476f, 15.7099f, 10.7884f, 15.2789f, 10.8516f, 14.7724f)
                curveTo(10.9241f, 14.1916f, 11f, 13.278f, 11f, 12f)
                curveTo(11f, 10.722f, 10.9241f, 9.80844f, 10.8516f, 9.22759f)
                curveTo(10.7884f, 8.72108f, 10.476f, 8.29012f, 9.98088f, 8.16596f)
                curveTo(9.62401f, 8.07646f, 9.13369f, 8f, 8.5f, 8f)
                curveTo(7.86631f, 8f, 7.37599f, 8.07646f, 7.01913f, 8.16596f)
                curveTo(6.52402f, 8.29012f, 6.21158f, 8.72108f, 6.14839f, 9.22759f)
                curveTo(6.07593f, 9.80844f, 6f, 10.722f, 6f, 12f)
                close()
            }
        }.also { _sidebar = it }

    /** `skolengo.svg` */
    val Skolengo: ImageVector
        get() = _skolengo ?: icon("Skolengo", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12f, 2.28577f)
                curveTo(14.3988f, 2.28588f, 16.6007f, 3.13552f, 18.3232f, 4.54651f)
                lineTo(18.3604f, 4.51038f)
                lineTo(19.7744f, 5.92542f)
                lineTo(19.7373f, 5.96155f)
                curveTo(20.7301f, 7.1769f, 21.4443f, 8.63069f, 21.7812f, 10.2252f)
                lineTo(21.7822f, 10.2262f)
                curveTo(21.7835f, 10.2323f, 21.7839f, 10.2386f, 21.7852f, 10.2448f)
                lineTo(21.7939f, 10.2819f)
                lineTo(21.7949f, 10.2955f)
                curveTo(21.9274f, 10.9458f, 22f, 11.6193f, 22f, 12.3102f)
                curveTo(22f, 16.5989f, 19.3118f, 20.2535f, 15.5332f, 21.6852f)
                lineTo(15.5469f, 21.736f)
                lineTo(13.6162f, 22.2535f)
                lineTo(13.6025f, 22.2037f)
                curveTo(13.0806f, 22.2885f, 12.5448f, 22.3336f, 11.999f, 22.3336f)
                curveTo(10.9166f, 22.3336f, 9.87398f, 22.159f, 8.89746f, 21.8395f)
                curveTo(8.88533f, 21.8355f, 8.87344f, 21.8318f, 8.86133f, 21.8278f)
                lineTo(8.84277f, 21.8219f)
                lineTo(8.83789f, 21.819f)
                curveTo(4.86571f, 20.4921f, 2.00004f, 16.7386f, 2f, 12.3102f)
                curveTo(2.00001f, 11.7527f, 2.04597f, 11.2059f, 2.13379f, 10.6735f)
                lineTo(2.08691f, 10.6608f)
                lineTo(2.34473f, 9.69983f)
                lineTo(2.3457f, 9.69592f)
                lineTo(2.60547f, 8.72815f)
                lineTo(2.65527f, 8.74182f)
                curveTo(3.22563f, 7.24109f, 4.14331f, 5.91335f, 5.31152f, 4.85901f)
                lineTo(5.35547f, 4.81995f)
                lineTo(5.36719f, 4.81018f)
                curveTo(7.13109f, 3.24166f, 9.45515f, 2.28586f, 12f, 2.28577f)
                close()
                moveTo(8.50391f, 16.902f)
                curveTo(8.49346f, 17.1686f, 8.48649f, 17.4281f, 8.49023f, 17.6979f)
                curveTo(8.499f, 18.3261f, 8.57144f, 18.7919f, 8.73438f, 19.1461f)
                curveTo(8.87388f, 19.4491f, 9.10504f, 19.7225f, 9.55957f, 19.9469f)
                curveTo(9.56607f, 19.9501f, 9.57251f, 19.9535f, 9.5791f, 19.9567f)
                curveTo(10.3428f, 20.2f, 11.1547f, 20.3336f, 11.999f, 20.3336f)
                curveTo(12.3853f, 20.3336f, 12.7653f, 20.305f, 13.1367f, 20.2516f)
                lineTo(13.1357f, 20.2496f)
                curveTo(13.1321f, 20.2275f, 13.1304f, 20.2052f, 13.127f, 20.1832f)
                curveTo(13.1072f, 20.0587f, 13.0904f, 19.936f, 13.0762f, 19.8151f)
                curveTo(13.071f, 19.7705f, 13.066f, 19.7263f, 13.0615f, 19.6823f)
                curveTo(13.0487f, 19.5569f, 13.0381f, 19.4336f, 13.0312f, 19.3121f)
                curveTo(13.0286f, 19.2647f, 13.0281f, 19.2174f, 13.0264f, 19.1705f)
                curveTo(13.0222f, 19.0592f, 13.0196f, 18.9495f, 13.0205f, 18.8414f)
                curveTo(13.0207f, 18.8251f, 13.0202f, 18.8088f, 13.0205f, 18.7926f)
                curveTo(13.0249f, 18.513f, 13.0457f, 18.2437f, 13.084f, 17.985f)
                curveTo(12.7329f, 18.0523f, 12.37f, 18.0895f, 11.999f, 18.0895f)
                curveTo(10.6822f, 18.0893f, 9.472f, 17.6454f, 8.50391f, 16.902f)
                close()
                moveTo(12f, 8.53088f)
                curveTo(9.92246f, 8.53088f, 8.23362f, 10.2205f, 8.2334f, 12.3102f)
                curveTo(8.23342f, 12.6049f, 8.27178f, 12.8975f, 8.34082f, 13.1881f)
                lineTo(8.34277f, 13.1959f)
                curveTo(8.74171f, 14.8585f, 10.2289f, 16.0892f, 11.999f, 16.0895f)
                curveTo(13.005f, 16.0895f, 13.9167f, 15.6914f, 14.5957f, 15.0416f)
                lineTo(14.5977f, 15.0406f)
                curveTo(14.6221f, 15.0172f, 14.6489f, 14.9934f, 14.6592f, 14.984f)
                curveTo(14.6709f, 14.9732f, 14.6758f, 14.9684f, 14.6758f, 14.9684f)
                curveTo(15.3504f, 14.2843f, 15.7656f, 13.3469f, 15.7656f, 12.3102f)
                curveTo(15.7656f, 10.6204f, 14.6604f, 9.18913f, 13.1357f, 8.70569f)
                lineTo(13.127f, 8.70374f)
                lineTo(13.124f, 8.70276f)
                curveTo(13.1184f, 8.70133f, 13.1018f, 8.6973f, 13.0889f, 8.69397f)
                curveTo(13.0741f, 8.69018f, 13.0541f, 8.68461f, 13.0322f, 8.67834f)
                curveTo(12.6987f, 8.5831f, 12.3532f, 8.53091f, 12f, 8.53088f)
                close()
                moveTo(18.1475f, 7.45178f)
                curveTo(18.0993f, 7.49006f, 18.0519f, 7.5284f, 18.0039f, 7.56506f)
                curveTo(17.9473f, 7.60827f, 17.8905f, 7.65006f, 17.834f, 7.69104f)
                curveTo(17.7405f, 7.75885f, 17.6479f, 7.82458f, 17.5547f, 7.88635f)
                curveTo(17.5214f, 7.90837f, 17.4873f, 7.92857f, 17.4541f, 7.94983f)
                curveTo(17.3788f, 7.99805f, 17.3036f, 8.04416f, 17.2285f, 8.0885f)
                curveTo(17.1805f, 8.11681f, 17.1329f, 8.14476f, 17.085f, 8.17151f)
                curveTo(16.9943f, 8.22211f, 16.9039f, 8.27001f, 16.8135f, 8.31506f)
                curveTo(16.7657f, 8.33885f, 16.7177f, 8.36116f, 16.6699f, 8.38342f)
                curveTo(16.6132f, 8.40987f, 16.5566f, 8.43529f, 16.5f, 8.45959f)
                curveTo(16.4506f, 8.48078f, 16.4019f, 8.50253f, 16.3525f, 8.52209f)
                curveTo(17.2323f, 9.53633f, 17.7656f, 10.8604f, 17.7656f, 12.3102f)
                curveTo(17.7656f, 12.5573f, 17.7479f, 12.8007f, 17.7178f, 13.0397f)
                curveTo(17.9726f, 12.9047f, 18.2153f, 12.7734f, 18.4551f, 12.6276f)
                curveTo(18.6504f, 12.5087f, 18.822f, 12.3931f, 18.9717f, 12.2789f)
                curveTo(19.1713f, 12.1265f, 19.332f, 11.9763f, 19.457f, 11.8219f)
                curveTo(19.4882f, 11.7834f, 19.5171f, 11.7447f, 19.5439f, 11.7057f)
                curveTo(19.6151f, 11.6021f, 19.6761f, 11.4887f, 19.7227f, 11.36f)
                curveTo(19.7987f, 11.1487f, 19.835f, 10.8958f, 19.8105f, 10.5758f)
                curveTo(19.547f, 9.3763f, 19.0156f, 8.278f, 18.2822f, 7.34534f)
                curveTo(18.2377f, 7.38206f, 18.1919f, 7.41645f, 18.1475f, 7.45178f)
                close()
                moveTo(7.57129f, 6.05823f)
                curveTo(7.49012f, 6.05813f, 7.4073f, 6.06424f, 7.32227f, 6.07874f)
                curveTo(7.11653f, 6.11389f, 6.89811f, 6.19801f, 6.65625f, 6.35413f)
                curveTo(6.63662f, 6.36679f, 6.61661f, 6.37954f, 6.59668f, 6.39319f)
                curveTo(5.72141f, 7.19784f, 5.027f, 8.19518f, 4.57715f, 9.31702f)
                curveTo(4.60183f, 9.32636f, 4.62597f, 9.33684f, 4.65039f, 9.34631f)
                curveTo(4.76522f, 9.39082f, 4.87722f, 9.43661f, 4.98633f, 9.48401f)
                curveTo(5.02221f, 9.49959f, 5.0575f, 9.51597f, 5.09277f, 9.53186f)
                curveTo(5.21342f, 9.58624f, 5.33076f, 9.64183f, 5.44434f, 9.69983f)
                curveTo(5.47838f, 9.71719f, 5.5115f, 9.73585f, 5.54492f, 9.75354f)
                curveTo(5.6283f, 9.79772f, 5.70954f, 9.84311f, 5.78906f, 9.88928f)
                curveTo(5.82638f, 9.91092f, 5.86391f, 9.93166f, 5.90039f, 9.95374f)
                curveTo(5.99505f, 10.0111f, 6.08668f, 10.0702f, 6.17578f, 10.1305f)
                curveTo(6.22045f, 10.1607f, 6.26432f, 10.1913f, 6.30762f, 10.2223f)
                curveTo(6.39234f, 10.2829f, 6.47515f, 10.3445f, 6.55469f, 10.4078f)
                curveTo(7.09271f, 8.86115f, 8.26711f, 7.61285f, 9.76562f, 6.98108f)
                curveTo(9.65632f, 6.91231f, 9.54823f, 6.84475f, 9.43945f, 6.77893f)
                curveTo(9.3215f, 6.70788f, 9.20273f, 6.63818f, 9.08008f, 6.56995f)
                curveTo(8.94399f, 6.49424f, 8.81484f, 6.42662f, 8.69141f, 6.3678f)
                curveTo(8.62986f, 6.33846f, 8.56947f, 6.3119f, 8.51074f, 6.28674f)
                curveTo(8.21631f, 6.16067f, 7.95602f, 6.0868f, 7.71582f, 6.06506f)
                curveTo(7.67323f, 6.06123f, 7.6303f, 6.05872f, 7.58691f, 6.05823f)
                curveTo(7.58171f, 6.05817f, 7.5765f, 6.05823f, 7.57129f, 6.05823f)
                close()
            }
        }.also { _skolengo = it }

    /** `sparkles.svg` */
    val Sparkles: ImageVector
        get() = _sparkles ?: icon("Sparkles") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.6468f, 16.8589f)
                curveTo(11.56f, 19.0445f, 11.0166f, 20.1373f, 10.2354f, 20.4022f)
                curveTo(9.8188f, 20.5435f, 9.36724f, 20.5435f, 8.95064f, 20.4022f)
                curveTo(8.16948f, 20.1373f, 7.62607f, 19.0445f, 6.53925f, 16.8589f)
                curveTo(5.38268f, 16.6575f, 4.8044f, 16.5569f, 4.66322f, 16.5099f)
                curveTo(2.77517f, 15.8825f, 2.86171f, 13.1828f, 4.78608f, 12.6776f)
                curveTo(4.92997f, 12.6398f, 5.4664f, 12.5815f, 6.53925f, 12.4649f)
                curveTo(7.60286f, 10.2132f, 8.13467f, 9.08735f, 8.90409f, 8.80503f)
                curveTo(9.34888f, 8.64183f, 9.83716f, 8.64183f, 10.2819f, 8.80503f)
                curveTo(11.0514f, 9.08735f, 11.5832f, 10.2132f, 12.6468f, 12.4649f)
                curveTo(13.8235f, 12.5794f, 14.4118f, 12.6367f, 14.5561f, 12.6728f)
                curveTo(16.5154f, 13.1637f, 16.5948f, 15.9188f, 14.667f, 16.5217f)
                curveTo(14.5251f, 16.5661f, 13.899f, 16.6637f, 12.6468f, 16.8589f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.294f, 9.11395f)
                lineTo(14.0434f, 8.97309f)
                curveTo(13.0998f, 8.44293f, 12.628f, 8.17785f, 12.4953f, 7.86028f)
                curveTo(12.3686f, 7.55716f, 12.3988f, 7.21115f, 12.5763f, 6.93464f)
                curveTo(12.7621f, 6.64495f, 13.2728f, 6.46582f, 14.294f, 6.10755f)
                curveTo(15.0622f, 4.67727f, 15.4462f, 3.96213f, 15.9765f, 3.76466f)
                curveTo(16.3142f, 3.63891f, 16.6858f, 3.63891f, 17.0235f, 3.76466f)
                curveTo(17.5538f, 3.96213f, 17.9378f, 4.67727f, 18.7059f, 6.10755f)
                curveTo(19.7272f, 6.46582f, 20.2379f, 6.64495f, 20.4237f, 6.93464f)
                curveTo(20.6011f, 7.21115f, 20.6314f, 7.55716f, 20.5047f, 7.86028f)
                curveTo(20.372f, 8.17785f, 19.9002f, 8.44293f, 18.9566f, 8.97309f)
                lineTo(18.7059f, 9.11396f)
                curveTo(17.9167f, 10.5043f, 17.5221f, 11.1995f, 16.9801f, 11.3826f)
                curveTo(16.6687f, 11.4878f, 16.3313f, 11.4878f, 16.0199f, 11.3826f)
                curveTo(15.4779f, 11.1995f, 15.0833f, 10.5043f, 14.294f, 9.11395f)
                close()
            }
        }.also { _sparkles = it }

    /** `star.svg` */
    val Star: ImageVector
        get() = _star ?: icon("Star") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.82032f, 8.83999f)
                lineTo(6.25654f, 14.0434f)
                lineTo(12f, 17.68f)
                lineTo(17.7435f, 14.0434f)
                lineTo(16.1797f, 8.83999f)
                horizontalLineTo(7.82032f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 17.68f)
                curveTo(14.7225f, 20.2309f, 16.0837f, 21.5063f, 17.0809f, 21.3186f)
                curveTo(17.4986f, 21.2399f, 17.8805f, 21.0302f, 18.171f, 20.7198f)
                curveTo(18.8643f, 19.979f, 18.5182f, 18.146f, 17.8259f, 14.48f)
                lineTo(17.7435f, 14.0434f)
                lineTo(12f, 17.68f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.1797f, 8.83999f)
                lineTo(17.7435f, 14.0434f)
                curveTo(20.0495f, 12.9774f, 21.2026f, 12.4444f, 21.5049f, 12.0426f)
                curveTo(22.2419f, 11.0633f, 21.9327f, 9.65753f, 20.8528f, 9.07784f)
                curveTo(20.4098f, 8.83999f, 19.1395f, 8.83999f, 16.599f, 8.83999f)
                horizontalLineTo(16.1797f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.82032f, 8.83999f)
                horizontalLineTo(16.1797f)
                lineTo(15.6162f, 7.64815f)
                curveTo(14.0498f, 4.33535f, 13.2667f, 2.67896f, 12f, 2.67896f)
                curveTo(10.7333f, 2.67896f, 9.95018f, 4.33535f, 8.38384f, 7.64815f)
                lineTo(7.82032f, 8.83999f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.1741f, 14.48f)
                curveTo(5.48181f, 18.146f, 5.13567f, 19.979f, 5.829f, 20.7198f)
                curveTo(6.11951f, 21.0302f, 6.50136f, 21.2399f, 6.91915f, 21.3186f)
                curveTo(7.91626f, 21.5063f, 9.27751f, 20.2309f, 12f, 17.68f)
                lineTo(6.25654f, 14.0434f)
                lineTo(6.1741f, 14.48f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.25654f, 14.0434f)
                lineTo(7.82032f, 8.83999f)
                horizontalLineTo(7.40101f)
                curveTo(4.86049f, 8.83999f, 3.59024f, 8.83999f, 3.14716f, 9.07784f)
                curveTo(2.0673f, 9.65753f, 1.7581f, 11.0633f, 2.49508f, 12.0426f)
                curveTo(2.79746f, 12.4444f, 3.95049f, 12.9774f, 6.25654f, 14.0434f)
                close()
            }
        }.also { _star = it }

    /** `stop.svg` */
    val Stop: ImageVector
        get() = _stop ?: icon("Stop") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 4.5f)
                curveTo(11.278f, 4.5f, 10.557f, 4.527f, 9.837f, 4.568f)
                curveTo(9.317f, 4.598f, 8.784f, 4.627f, 8.274f, 4.736f)
                curveTo(6.926f, 5.025f, 5.762f, 5.9f, 5.139f, 7.133f)
                curveTo(4.914f, 7.576f, 4.762f, 8.057f, 4.685f, 8.548f)
                curveTo(4.518f, 9.613f, 4.511f, 10.723f, 4.502f, 11.799f)
                curveTo(4.495f, 12.552f, 4.513f, 13.307f, 4.561f, 14.059f)
                curveTo(4.597f, 14.614f, 4.619f, 15.18f, 4.736f, 15.725f)
                curveTo(5.015f, 17.025f, 5.841f, 18.166f, 7.014f, 18.802f)
                curveTo(7.408f, 19.015f, 7.836f, 19.17f, 8.274f, 19.264f)
                curveTo(9.308f, 19.486f, 10.73f, 19.489f, 11.799f, 19.498f)
                curveTo(12.552f, 19.505f, 13.307f, 19.487f, 14.059f, 19.439f)
                curveTo(14.614f, 19.403f, 15.18f, 19.381f, 15.725f, 19.264f)
                curveTo(17.072f, 18.975f, 18.24f, 18.1f, 18.861f, 16.867f)
                curveTo(19.086f, 16.423f, 19.238f, 15.943f, 19.315f, 15.451f)
                curveTo(19.485f, 14.369f, 19.492f, 13.242f, 19.497f, 12.149f)
                curveTo(19.5f, 11.371f, 19.485f, 10.591f, 19.431f, 9.815f)
                curveTo(19.395f, 9.301f, 19.372f, 8.779f, 19.264f, 8.274f)
                curveTo(18.975f, 6.927f, 18.1f, 5.76f, 16.867f, 5.139f)
                curveTo(16.423f, 4.914f, 15.943f, 4.762f, 15.451f, 4.685f)
                curveTo(14.332f, 4.509f, 13.131f, 4.5f, 12f, 4.5f)
                close()
            }
        }.also { _stop = it }

    /** `sun.svg` */
    val Sun: ImageVector
        get() = _sun ?: icon("Sun", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15f, 12.8572f)
                curveTo(15f, 14.514f, 13.6569f, 15.8572f, 12f, 15.8572f)
                curveTo(10.3431f, 15.8572f, 9f, 14.514f, 9f, 12.8572f)
                curveTo(9f, 11.2003f, 10.3431f, 9.85718f, 12f, 9.85718f)
                curveTo(13.6569f, 9.85718f, 15f, 11.2003f, 15f, 12.8572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.9994f, 9.85732f)
                curveTo(13.6563f, 9.85732f, 14.9994f, 11.2005f, 14.9994f, 12.8573f)
                curveTo(14.9993f, 14.514f, 13.6562f, 15.8573f, 11.9994f, 15.8573f)
                curveTo(10.3429f, 15.8571f, 8.99959f, 14.5139f, 8.99943f, 12.8573f)
                curveTo(8.99943f, 11.2006f, 10.3428f, 9.85754f, 11.9994f, 9.85732f)
                close()
            }
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.224f, 2.71279f)
                curveTo(13.1976f, 2.82269f, 13.8745f, 3.93342f, 15.2279f, 6.1542f)
                curveTo(17.808f, 5.82774f, 19.0985f, 5.66373f, 19.7914f, 6.35635f)
                curveTo(19.8975f, 6.46241f, 19.9909f, 6.58086f, 20.0707f, 6.70791f)
                curveTo(20.5916f, 7.53758f, 20.1456f, 8.75872f, 19.2533f, 11.2011f)
                curveTo(21.1171f, 13.0146f, 22.0492f, 13.9219f, 21.9399f, 14.8954f)
                curveTo(21.9231f, 15.0444f, 21.8898f, 15.1914f, 21.8403f, 15.3329f)
                curveTo(21.5165f, 16.2576f, 20.283f, 16.6707f, 17.8168f, 17.496f)
                curveTo(17.561f, 20.084f, 17.4324f, 21.3779f, 16.6029f, 21.8993f)
                curveTo(16.4762f, 21.979f, 16.3409f, 22.0442f, 16.1996f, 22.0937f)
                curveTo(15.2748f, 22.4171f, 14.1824f, 21.7104f, 11.9994f, 20.2968f)
                curveTo(9.81658f, 21.7103f, 8.72506f, 22.4171f, 7.80021f, 22.0937f)
                curveTo(7.65874f, 22.0441f, 7.52282f, 21.9791f, 7.39592f, 21.8993f)
                curveTo(6.56669f, 21.3778f, 6.43883f, 20.0837f, 6.18303f, 17.496f)
                curveTo(3.71676f, 16.6707f, 2.48338f, 16.2576f, 2.15959f, 15.3329f)
                curveTo(2.11005f, 15.1914f, 2.07674f, 15.0444f, 2.05998f, 14.8954f)
                curveTo(1.95064f, 13.9218f, 2.88271f, 13.0146f, 4.7465f, 11.2011f)
                curveTo(3.8542f, 8.75861f, 3.40816f, 7.53759f, 3.92912f, 6.70791f)
                curveTo(4.00891f, 6.58086f, 4.10231f, 6.46241f, 4.20842f, 6.35635f)
                curveTo(4.9014f, 5.66383f, 6.19193f, 5.82775f, 8.77189f, 6.1542f)
                curveTo(10.1253f, 3.93342f, 10.8022f, 2.82269f, 11.7758f, 2.71279f)
                curveTo(11.9247f, 2.696f, 12.0751f, 2.69599f, 12.224f, 2.71279f)
                close()
                moveTo(11.9994f, 7.85732f)
                curveTo(9.23819f, 7.85754f, 6.99943f, 10.096f, 6.99943f, 12.8573f)
                curveTo(6.99959f, 15.6185f, 9.23829f, 17.8571f, 11.9994f, 17.8573f)
                curveTo(14.7608f, 17.8573f, 16.9993f, 15.6186f, 16.9994f, 12.8573f)
                curveTo(16.9994f, 10.0959f, 14.7609f, 7.85732f, 11.9994f, 7.85732f)
                close()
            }
        }.also { _sun = it }

    /** `sunrise.svg` */
    val Sunrise: ImageVector
        get() = _sunrise ?: icon("Sunrise", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.228f, 8.15411f)
                curveTo(17.8084f, 7.82777f, 19.0986f, 7.66461f, 19.7915f, 8.35731f)
                curveTo(19.8976f, 8.46339f, 19.9915f, 8.58107f, 20.0712f, 8.70814f)
                curveTo(20.5923f, 9.53789f, 20.146f, 10.7592f, 19.2534f, 13.202f)
                curveTo(19.442f, 13.3854f, 19.5363f, 13.4772f, 19.5869f, 13.5346f)
                curveTo(20.6783f, 14.7726f, 19.8852f, 16.7252f, 18.2396f, 16.8514f)
                curveTo(18.1633f, 16.8572f, 18.0317f, 16.8572f, 17.7686f, 16.8572f)
                horizontalLineTo(17.2925f)
                curveTo(17.1848f, 16.8572f, 17.1309f, 16.8572f, 17.1015f, 16.8528f)
                curveTo(16.8686f, 16.818f, 16.735f, 16.6424f, 16.7636f, 16.4087f)
                curveTo(16.7672f, 16.3791f, 16.7848f, 16.3157f, 16.8199f, 16.1888f)
                curveTo(16.9373f, 15.7649f, 17.0005f, 15.3185f, 17.0005f, 14.8572f)
                curveTo(17.0005f, 12.096f, 14.7617f, 9.85748f, 12.0005f, 9.85723f)
                curveTo(9.23906f, 9.85723f, 7.00049f, 12.0958f, 7.00049f, 14.8572f)
                curveTo(7.00049f, 15.3184f, 7.06323f, 15.7648f, 7.18033f, 16.1887f)
                curveTo(7.21545f, 16.3158f, 7.23302f, 16.3794f, 7.23661f, 16.4089f)
                curveTo(7.26505f, 16.6426f, 7.13156f, 16.818f, 6.89869f, 16.8528f)
                curveTo(6.86928f, 16.8572f, 6.81535f, 16.8572f, 6.7075f, 16.8572f)
                horizontalLineTo(6.23139f)
                curveTo(5.96827f, 16.8572f, 5.83672f, 16.8572f, 5.76035f, 16.8514f)
                curveTo(4.1148f, 16.7252f, 3.32166f, 14.7726f, 4.41306f, 13.5346f)
                curveTo(4.46371f, 13.4772f, 4.558f, 13.3854f, 4.74658f, 13.202f)
                curveTo(3.854f, 10.7592f, 3.40772f, 9.53789f, 3.92876f, 8.70814f)
                curveTo(4.00855f, 8.58107f, 4.10239f, 8.46339f, 4.2085f, 8.35731f)
                curveTo(4.90141f, 7.66461f, 6.19159f, 7.82777f, 8.77197f, 8.15411f)
                curveTo(10.1255f, 5.93339f, 10.8023f, 4.82303f, 11.7758f, 4.71308f)
                curveTo(11.925f, 4.69622f, 12.0757f, 4.69623f, 12.225f, 4.71311f)
                curveTo(13.1984f, 4.82319f, 13.8749f, 5.9335f, 15.228f, 8.15411f)
                close()
                moveTo(12.0005f, 11.8572f)
                curveTo(13.6571f, 11.8575f, 15.0005f, 13.2005f, 15.0005f, 14.8572f)
                curveTo(15.0005f, 15.2746f, 14.9144f, 15.6715f, 14.7597f, 16.032f)
                curveTo(14.6586f, 16.2674f, 14.6081f, 16.3851f, 14.2581f, 16.6867f)
                curveTo(13.908f, 16.9884f, 13.7031f, 17.0423f, 13.2931f, 17.1501f)
                curveTo(12.8781f, 17.2592f, 12.3957f, 17.3571f, 12.0005f, 17.3572f)
                curveTo(11.605f, 17.3572f, 11.1223f, 17.2593f, 10.707f, 17.1501f)
                curveTo(10.2971f, 17.0423f, 10.0922f, 16.9884f, 9.74196f, 16.6864f)
                curveTo(9.39173f, 16.3844f, 9.34136f, 16.2668f, 9.24064f, 16.0317f)
                curveTo(9.08622f, 15.6712f, 9.0005f, 15.2745f, 9.00049f, 14.8572f)
                curveTo(9.00049f, 13.2004f, 10.3436f, 11.8572f, 12.0005f, 11.8572f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 21.8572f)
                curveTo(14.7739f, 21.8572f, 16.6893f, 21.8035f, 17.8274f, 21.7571f)
                curveTo(18.6772f, 21.7224f, 19.6913f, 21.5638f, 19.9415f, 20.751f)
                curveTo(19.9782f, 20.6318f, 20f, 20.5006f, 20f, 20.3572f)
                curveTo(20f, 20.2138f, 19.9782f, 20.0826f, 19.9415f, 19.9633f)
                curveTo(19.6913f, 19.1505f, 18.6772f, 18.9919f, 17.8274f, 18.9573f)
                curveTo(16.6893f, 18.9108f, 14.7739f, 18.8572f, 12f, 18.8572f)
                curveTo(9.2261f, 18.8572f, 7.31068f, 18.9108f, 6.17255f, 18.9573f)
                curveTo(5.32281f, 18.9919f, 4.30865f, 19.1505f, 4.05847f, 19.9633f)
                curveTo(4.02176f, 20.0826f, 4f, 20.2138f, 4f, 20.3572f)
                curveTo(4f, 20.5006f, 4.02176f, 20.6318f, 4.05847f, 20.751f)
                curveTo(4.30865f, 21.5638f, 5.32281f, 21.7224f, 6.17255f, 21.7571f)
                curveTo(7.31068f, 21.8035f, 9.2261f, 21.8572f, 12f, 21.8572f)
                close()
            }
        }.also { _sunrise = it }

    /** `tag.svg` */
    val Tag: ImageVector
        get() = _tag ?: icon("Tag") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(11.295f, 20.562f)
                lineTo(11.241f, 20.611f)
                curveTo(12.666f, 21.221f, 13.45f, 20.623f, 14.553f, 19.756f)
                curveTo(16.436f, 18.277f, 18.149f, 16.59f, 19.634f, 14.71f)
                curveTo(20.528f, 13.579f, 21.249f, 12.732f, 20.611f, 11.241f)
                lineTo(20.562f, 11.295f)
                curveTo(20.328f, 10.724f, 19.917f, 10.283f, 19.523f, 9.817f)
                curveTo(18.939f, 9.126f, 18.327f, 8.457f, 17.693f, 7.811f)
                curveTo(16.66f, 6.757f, 15.572f, 5.767f, 14.437f, 4.825f)
                curveTo(13.828f, 4.32f, 13.209f, 3.762f, 12.452f, 3.496f)
                curveTo(11.593f, 3.193f, 9.927f, 3.178f, 8.981f, 3.157f)
                curveTo(8.435f, 3.145f, 7.888f, 3.14f, 7.341f, 3.152f)
                curveTo(6.042f, 3.181f, 5.088f, 3.293f, 4.139f, 4.306f)
                curveTo(3.268f, 5.236f, 3.179f, 6.139f, 3.152f, 7.341f)
                curveTo(3.14f, 7.888f, 3.145f, 8.435f, 3.157f, 8.981f)
                curveTo(3.178f, 9.924f, 3.194f, 11.594f, 3.496f, 12.452f)
                curveTo(3.78f, 13.259f, 4.394f, 13.921f, 4.932f, 14.57f)
                curveTo(5.894f, 15.727f, 6.92f, 16.822f, 7.996f, 17.873f)
                curveTo(8.736f, 18.595f, 10.401f, 20.195f, 11.295f, 20.562f)
                close()
                moveTo(9.898f, 8.607f)
                curveTo(9.768f, 9.392f, 9.04f, 10.035f, 8.215f, 9.898f)
                curveTo(7.43f, 9.768f, 6.787f, 9.04f, 6.924f, 8.215f)
                curveTo(7.054f, 7.429f, 7.78f, 6.787f, 8.607f, 6.924f)
                curveTo(9.393f, 7.054f, 10.035f, 7.78f, 9.898f, 8.607f)
                close()
            }
        }.also { _tag = it }

    /** `tasks.svg` */
    val Tasks: ImageVector
        get() = _tasks ?: icon("Tasks") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.0002f, 3.00012f)
                curveTo(13.4833f, 3.00013f, 14.7483f, 3.07262f, 15.8049f, 3.17883f)
                curveTo(18.5278f, 3.45259f, 20.5476f, 5.47159f, 20.8215f, 8.19446f)
                curveTo(20.9277f, 9.25118f, 21.0002f, 10.5168f, 21.0002f, 12.0001f)
                curveTo(21.0002f, 13.4832f, 20.9277f, 14.7482f, 20.8215f, 15.8048f)
                curveTo(20.5477f, 18.5279f, 18.5279f, 20.5476f, 15.8049f, 20.8214f)
                curveTo(14.7483f, 20.9276f, 13.4833f, 21.0001f, 12.0002f, 21.0001f)
                curveTo(10.5169f, 21.0001f, 9.25124f, 20.9277f, 8.19452f, 20.8214f)
                curveTo(5.47162f, 20.5475f, 3.45265f, 18.5278f, 3.17889f, 15.8048f)
                curveTo(3.07268f, 14.7482f, 3.00019f, 13.4832f, 3.00018f, 12.0001f)
                curveTo(3.00018f, 10.5168f, 3.07266f, 9.25118f, 3.17889f, 8.19446f)
                curveTo(3.4528f, 5.47171f, 5.47175f, 3.4527f, 8.19452f, 3.17883f)
                curveTo(9.25124f, 3.07259f, 10.5169f, 3.00012f, 12.0002f, 3.00012f)
                close()
                moveTo(17.6291f, 7.22278f)
                curveTo(17.1997f, 6.87551f, 16.5702f, 6.94195f, 16.2228f, 7.37122f)
                lineTo(10.4504f, 14.507f)
                lineTo(8.23651f, 12.2931f)
                lineTo(8.16034f, 12.2247f)
                curveTo(7.76757f, 11.9044f, 7.18856f, 11.927f, 6.82245f, 12.2931f)
                curveTo(6.43195f, 12.6836f, 6.43193f, 13.3166f, 6.82245f, 13.7072f)
                lineTo(9.03632f, 15.921f)
                curveTo(9.87617f, 16.7608f, 11.2591f, 16.6882f, 12.006f, 15.7648f)
                lineTo(17.7775f, 8.62903f)
                curveTo(18.1248f, 8.19971f, 18.0583f, 7.57014f, 17.6291f, 7.22278f)
                close()
            }
        }.also { _tasks = it }

    /** `text-bubble-2.svg` */
    val TextBubble2: ImageVector
        get() = _textbubble2 ?: icon("TextBubble2") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 5f)
                curveTo(14.7106f, 5f, 16.6927f, 5.16192f, 18.0059f, 5.32617f)
                curveTo(19.2948f, 5.48741f, 20.3734f, 6.30734f, 20.6562f, 7.5752f)
                curveTo(20.8446f, 8.4195f, 21f, 9.55429f, 21f, 11f)
                curveTo(21f, 12.4457f, 20.8446f, 13.5805f, 20.6562f, 14.4248f)
                curveTo(20.3734f, 15.6927f, 19.2948f, 16.5126f, 18.0059f, 16.6738f)
                curveTo(17.1111f, 16.7857f, 15.9058f, 16.896f, 14.3711f, 16.9551f)
                curveTo(14.0238f, 16.9685f, 13.7053f, 17.1571f, 13.5264f, 17.4551f)
                curveTo(13.5034f, 17.4933f, 13.48f, 17.5324f, 13.4561f, 17.5723f)
                curveTo(12.9277f, 18.4529f, 12.6639f, 18.8938f, 12.3057f, 19.0088f)
                curveTo(12.107f, 19.0725f, 11.893f, 19.0726f, 11.6943f, 19.0088f)
                curveTo(11.3361f, 18.8937f, 11.0723f, 18.4528f, 10.5439f, 17.5723f)
                curveTo(10.5199f, 17.5322f, 10.4967f, 17.4925f, 10.4736f, 17.4541f)
                curveTo(10.2944f, 17.1564f, 9.97519f, 16.9685f, 9.62793f, 16.9551f)
                curveTo(8.09371f, 16.896f, 6.88866f, 16.7857f, 5.99414f, 16.6738f)
                curveTo(4.70521f, 16.5126f, 3.62655f, 15.6926f, 3.34375f, 14.4248f)
                curveTo(3.15542f, 13.5805f, 3f, 12.4457f, 3f, 11f)
                curveTo(3f, 9.55431f, 3.15542f, 8.41949f, 3.34375f, 7.5752f)
                curveTo(3.62655f, 6.30737f, 4.70521f, 5.48745f, 5.99414f, 5.32617f)
                curveTo(7.30725f, 5.16192f, 9.28934f, 5f, 12f, 5f)
                close()
                moveTo(12f, 10f)
                curveTo(10.8904f, 10f, 10.0555f, 10.0228f, 9.47461f, 10.0479f)
                curveTo(8.79575f, 10.0771f, 8f, 10.3205f, 8f, 11f)
                curveTo(8f, 11.6795f, 8.79575f, 11.9229f, 9.47461f, 11.9521f)
                curveTo(10.0555f, 11.9772f, 10.8904f, 12f, 12f, 12f)
                curveTo(13.1095f, 12f, 13.9445f, 11.9772f, 14.5254f, 11.9521f)
                curveTo(15.2043f, 11.9229f, 16f, 11.6795f, 16f, 11f)
                curveTo(16f, 10.3205f, 15.2043f, 10.0771f, 14.5254f, 10.0479f)
                curveTo(13.9445f, 10.0228f, 13.1095f, 10f, 12f, 10f)
                close()
            }
        }.also { _textbubble2 = it }

    /** `text-bubble.svg` */
    val TextBubble: ImageVector
        get() = _textbubble ?: icon("TextBubble") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd,
            ) {
                moveTo(12.5003f, 3f)
                curveTo(12.9251f, 3f, 13.3309f, 3.00598f, 13.7181f, 3.01758f)
                curveTo(17.8214f, 3.14057f, 20.8588f, 6.17892f, 20.9817f, 10.2822f)
                curveTo(20.9933f, 10.6694f, 21.0003f, 11.0752f, 21.0003f, 11.5f)
                curveTo(21.0003f, 11.9248f, 20.9933f, 12.3306f, 20.9817f, 12.7178f)
                curveTo(20.8588f, 16.8211f, 17.8214f, 19.8594f, 13.7181f, 19.9824f)
                curveTo(13.3309f, 19.994f, 12.9251f, 20f, 12.5003f, 20f)
                curveTo(12.0754f, 20f, 11.6688f, 19.994f, 11.2815f, 19.9824f)
                curveTo(10.5767f, 19.9613f, 9.90317f, 19.8532f, 9.2708f, 19.6689f)
                curveTo(8.7758f, 19.525f, 8.1667f, 19.6887f, 7.68681f, 19.877f)
                curveTo(7.37512f, 19.9992f, 6.96512f, 20.1196f, 6.44169f, 20.2734f)
                curveTo(5.14068f, 20.6557f, 4.48998f, 20.8465f, 4.09404f, 20.5645f)
                curveTo(4.00374f, 20.5001f, 3.92405f, 20.4213f, 3.85966f, 20.3311f)
                curveTo(3.57739f, 19.9351f, 3.76928f, 19.2837f, 4.15166f, 17.9824f)
                curveTo(4.3002f, 17.4769f, 4.41786f, 17.0766f, 4.53544f, 16.7686f)
                curveTo(4.69208f, 16.3581f, 4.74954f, 15.867f, 4.58427f, 15.46f)
                curveTo(4.24483f, 14.6243f, 4.04735f, 13.7016f, 4.01787f, 12.7178f)
                curveTo(4.00627f, 12.3306f, 4.00029f, 11.9248f, 4.00029f, 11.5f)
                curveTo(4.00029f, 11.0752f, 4.00627f, 10.6694f, 4.01787f, 10.2822f)
                curveTo(4.14084f, 6.17899f, 7.17834f, 3.14066f, 11.2815f, 3.01758f)
                curveTo(11.6688f, 3.00597f, 12.0754f, 3f, 12.5003f, 3f)
                close()
                moveTo(7.50029f, 10.5f)
                curveTo(6.67186f, 10.5f, 6.00029f, 11.1716f, 6.00029f, 12f)
                curveTo(6.00029f, 12.8284f, 6.67186f, 13.5f, 7.50029f, 13.5f)
                curveTo(8.32857f, 13.4998f, 9.00029f, 12.8283f, 9.00029f, 12f)
                curveTo(9.00029f, 11.1717f, 8.32857f, 10.5002f, 7.50029f, 10.5f)
                close()
                moveTo(12.5003f, 10.5f)
                curveTo(11.6719f, 10.5f, 11.0003f, 11.1716f, 11.0003f, 12f)
                curveTo(11.0003f, 12.8284f, 11.6719f, 13.5f, 12.5003f, 13.5f)
                curveTo(13.3286f, 13.4998f, 14.0003f, 12.8283f, 14.0003f, 12f)
                curveTo(14.0003f, 11.1717f, 13.3286f, 10.5002f, 12.5003f, 10.5f)
                close()
                moveTo(17.5003f, 10.5f)
                curveTo(16.6719f, 10.5f, 16.0003f, 11.1716f, 16.0003f, 12f)
                curveTo(16.0003f, 12.8284f, 16.6719f, 13.5f, 17.5003f, 13.5f)
                curveTo(18.3286f, 13.4998f, 19.0003f, 12.8283f, 19.0003f, 12f)
                curveTo(19.0003f, 11.1717f, 18.3286f, 10.5002f, 17.5003f, 10.5f)
                close()
            }
        }.also { _textbubble = it }

    /** `trash.svg` */
    val Trash: ImageVector
        get() = _trash ?: icon("Trash") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.876f, 10.2891f)
                curveTo(17.2815f, 10.2054f, 18.4841f, 10.1634f, 19.1094f, 10.876f)
                curveTo(19.7347f, 11.5886f, 19.5423f, 12.7465f, 19.1562f, 15.0625f)
                lineTo(18.835f, 16.9863f)
                curveTo(18.4359f, 19.3808f, 18.2367f, 20.5781f, 17.3975f, 21.2891f)
                curveTo(16.5582f, 22f, 15.3444f, 22f, 12.917f, 22f)
                horizontalLineTo(11.082f)
                curveTo(8.65486f, 22f, 7.44074f, 22f, 6.60156f, 21.2891f)
                curveTo(5.76256f, 20.5781f, 5.5631f, 19.3805f, 5.16406f, 16.9863f)
                lineTo(4.84375f, 15.0625f)
                curveTo(4.45778f, 12.7467f, 4.26459f, 11.5886f, 4.88965f, 10.876f)
                curveTo(5.51497f, 10.1633f, 6.71833f, 10.2054f, 9.12402f, 10.2891f)
                curveTo(10.0581f, 10.3216f, 11.0413f, 10.3428f, 12f, 10.3428f)
                curveTo(12.9587f, 10.3428f, 13.9418f, 10.3216f, 14.876f, 10.2891f)
                close()
                moveTo(8.5f, 12f)
                curveTo(7.94775f, 12f, 7.50001f, 12.4477f, 7.5f, 13f)
                verticalLineTo(19f)
                curveTo(7.5f, 19.5523f, 7.94774f, 20f, 8.5f, 20f)
                curveTo(9.05215f, 19.9998f, 9.5f, 19.5522f, 9.5f, 19f)
                verticalLineTo(13f)
                curveTo(9.49999f, 12.4478f, 9.05215f, 12.0002f, 8.5f, 12f)
                close()
                moveTo(12f, 12f)
                curveTo(11.4477f, 12f, 11f, 12.4477f, 11f, 13f)
                verticalLineTo(19f)
                curveTo(11f, 19.5523f, 11.4477f, 20f, 12f, 20f)
                curveTo(12.5522f, 19.9998f, 13f, 19.5522f, 13f, 19f)
                verticalLineTo(13f)
                curveTo(13f, 12.4478f, 12.5521f, 12.0002f, 12f, 12f)
                close()
                moveTo(15.5f, 12f)
                curveTo(14.9477f, 12f, 14.5f, 12.4477f, 14.5f, 13f)
                verticalLineTo(19f)
                curveTo(14.5f, 19.5523f, 14.9477f, 20f, 15.5f, 20f)
                curveTo(16.0522f, 19.9998f, 16.5f, 19.5522f, 16.5f, 19f)
                verticalLineTo(13f)
                curveTo(16.5f, 12.4478f, 16.0521f, 12.0002f, 15.5f, 12f)
                close()
                moveTo(12f, 2f)
                curveTo(13.2752f, 2f, 14.271f, 2.27648f, 14.9707f, 2.85449f)
                curveTo(15.6924f, 3.45088f, 15.9479f, 4.2418f, 15.9922f, 4.93652f)
                curveTo(16.0162f, 5.31286f, 15.9793f, 5.67654f, 15.9189f, 6f)
                horizontalLineTo(18.6494f)
                curveTo(19.3953f, 6.00014f, 19.9999f, 6.60474f, 20f, 7.35059f)
                curveTo(20f, 8.01305f, 19.5206f, 8.57368f, 18.8623f, 8.64746f)
                curveTo(17.5465f, 8.79493f, 15.1509f, 9f, 12f, 9f)
                curveTo(8.8491f, 9f, 6.4535f, 8.79493f, 5.1377f, 8.64746f)
                curveTo(4.47935f, 8.57368f, 4f, 8.01305f, 4f, 7.35059f)
                curveTo(4.00014f, 6.60474f, 4.60474f, 6.00014f, 5.35059f, 6f)
                horizontalLineTo(8.08105f)
                curveTo(8.02072f, 5.67654f, 7.98384f, 5.31286f, 8.00781f, 4.93652f)
                curveTo(8.05208f, 4.2418f, 8.30763f, 3.45088f, 9.0293f, 2.85449f)
                curveTo(9.729f, 2.27648f, 10.7248f, 2f, 12f, 2f)
                close()
                moveTo(12f, 4f)
                curveTo(10.9822f, 4f, 10.5121f, 4.22356f, 10.3037f, 4.39551f)
                curveTo(10.1178f, 4.54906f, 10.0234f, 4.75842f, 10.0039f, 5.06348f)
                curveTo(9.9847f, 5.36497f, 10.0475f, 5.70063f, 10.1367f, 6f)
                horizontalLineTo(13.8633f)
                curveTo(13.9525f, 5.70063f, 14.0153f, 5.36497f, 13.9961f, 5.06348f)
                curveTo(13.9766f, 4.75842f, 13.8822f, 4.54906f, 13.6963f, 4.39551f)
                curveTo(13.4879f, 4.22356f, 13.0178f, 4f, 12f, 4f)
                close()
            }
        }.also { _trash = it }

    /** `trending.svg` */
    val Trending: ImageVector
        get() = _trending ?: icon("Trending") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.25141f, 10.4804f)
                curveTo(8.7336f, 9.96367f, 9.5015f, 9.99794f, 10.0185f, 10.4797f)
                curveTo(10.6591f, 11.0775f, 11.2944f, 11.682f, 11.9271f, 12.2876f)
                curveTo(12.8802f, 11.3003f, 13.8351f, 10.3146f, 14.7894f, 9.32862f)
                horizontalLineTo(14.085f)
                curveTo(13.2568f, 9.32851f, 12.5854f, 8.65698f, 12.5852f, 7.82878f)
                curveTo(12.5852f, 7.00042f, 13.2567f, 6.32904f, 14.085f, 6.32894f)
                horizontalLineTo(18.1564f)
                curveTo(18.21f, 6.32293f, 18.2642f, 6.31997f, 18.3187f, 6.31996f)
                curveTo(18.7163f, 6.31988f, 19.103f, 6.48152f, 19.389f, 6.76743f)
                curveTo(19.6749f, 7.05341f, 19.8358f, 7.43953f, 19.8358f, 7.83706f)
                curveTo(19.8358f, 7.88972f, 19.8324f, 7.94206f, 19.8268f, 7.99382f)
                lineTo(19.8275f, 12.0714f)
                curveTo(19.8273f, 12.8997f, 19.156f, 13.5713f, 18.3277f, 13.5713f)
                curveTo(17.4995f, 13.5712f, 16.828f, 12.8996f, 16.8278f, 12.0714f)
                lineTo(16.8271f, 11.3664f)
                curveTo(15.525f, 12.6273f, 14.2234f, 13.8893f, 12.918f, 15.1471f)
                curveTo(12.3682f, 15.6766f, 11.5392f, 15.6966f, 11.0094f, 15.1471f)
                curveTo(10.3605f, 14.4736f, 9.71452f, 13.7964f, 9.07176f, 13.1169f)
                curveTo(8.37694f, 13.7488f, 7.67593f, 14.3759f, 6.97668f, 15.0034f)
                curveTo(6.75317f, 15.204f, 6.52952f, 15.4055f, 6.30687f, 15.607f)
                curveTo(6.11957f, 15.776f, 5.86634f, 15.8645f, 5.60804f, 15.8583f)
                curveTo(5.3492f, 15.8517f, 5.10566f, 15.7508f, 4.92718f, 15.5724f)
                curveTo(4.74872f, 15.3939f, 4.64791f, 15.1504f, 4.6413f, 14.8916f)
                curveTo(4.63508f, 14.6332f, 4.72357f, 14.3801f, 4.89265f, 14.1927f)
                curveTo(5.0941f, 13.9701f, 5.29558f, 13.7464f, 5.49618f, 13.5229f)
                curveTo(6.41017f, 12.5045f, 7.31865f, 11.4801f, 8.25141f, 10.4804f)
                close()
            }
        }.also { _trending = it }

    /** `underline.svg` */
    val Underline: ImageVector
        get() = _underline ?: icon("Underline") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5f, 19.8015f)
                curveTo(5f, 18.835f, 5.7835f, 18.0515f, 6.75f, 18.0515f)
                horizontalLineTo(17.25f)
                curveTo(18.2165f, 18.0515f, 19f, 18.835f, 19f, 19.8015f)
                curveTo(19f, 20.768f, 18.2165f, 21.5515f, 17.25f, 21.5515f)
                horizontalLineTo(6.75f)
                curveTo(5.7835f, 21.5515f, 5f, 20.768f, 5f, 19.8015f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.853f, 16.6433f)
                curveTo(10.6226f, 16.6433f, 9.48324f, 16.3243f, 8.43506f, 15.6863f)
                curveTo(7.38688f, 15.0483f, 6.54948f, 14.1938f, 5.92285f, 13.1228f)
                curveTo(5.30762f, 12.0404f, 5f, 10.8612f, 5f, 9.58521f)
                lineTo(5.06836f, 4.3352f)
                curveTo(5.06836f, 3.25f, 6.06734f, 2.44849f, 7.17041f, 2.44849f)
                curveTo(8.27348f, 2.44849f, 9.27246f, 3.25f, 9.27246f, 4.3352f)
                verticalLineTo(9.58521f)
                curveTo(9.27246f, 10.3713f, 9.52311f, 11.0435f, 10.0244f, 11.6018f)
                curveTo(10.5257f, 12.1487f, 11.1353f, 12.4221f, 11.853f, 12.4221f)
                curveTo(12.605f, 12.4221f, 13.2316f, 12.1487f, 13.7329f, 11.6018f)
                curveTo(14.2342f, 11.0435f, 14.4849f, 10.3713f, 14.4849f, 9.58521f)
                lineTo(14.502f, 4.3352f)
                curveTo(14.502f, 3.25f, 15.5009f, 2.44849f, 16.604f, 2.44849f)
                curveTo(17.7071f, 2.44849f, 18.7061f, 3.25f, 18.7061f, 4.3352f)
                lineTo(18.7573f, 9.58521f)
                curveTo(18.7573f, 10.8726f, 18.4497f, 12.0575f, 17.8345f, 13.1399f)
                curveTo(17.2078f, 14.2109f, 16.3761f, 15.0653f, 15.3394f, 15.7034f)
                curveTo(14.3026f, 16.33f, 13.1405f, 16.6433f, 11.853f, 16.6433f)
                close()
            }
        }.also { _underline = it }

    /** `unlock.svg` */
    val Unlock: ImageVector
        get() = _unlock ?: icon("Unlock", width = 24f, height = 25f, viewportWidth = 24f, viewportHeight = 25f) {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.3242f, 3.86597f)
                curveTo(14.4918f, 3.97785f, 16.1767f, 5.20996f, 17.1207f, 6.99546f)
                curveTo(17.5982f, 7.89861f, 16.8272f, 8.85718f, 15.8056f, 8.85718f)
                curveTo(15.1327f, 8.85718f, 14.5654f, 8.40635f, 14.1411f, 7.88401f)
                curveTo(13.587f, 7.20173f, 12.8118f, 6.85718f, 12f, 6.85718f)
                curveTo(10.5026f, 6.85718f, 9.12777f, 8.02866f, 9.03809f, 10.3308f)
                curveTo(9.01972f, 10.8024f, 9.00974f, 11.311f, 9.00488f, 11.8572f)
                horizontalLineTo(17.9941f)
                curveTo(17.9942f, 11.8695f, 17.995f, 11.8819f, 17.9951f, 11.8943f)
                curveTo(18.6507f, 11.9382f, 19.1124f, 12.0357f, 19.5f, 12.2595f)
                curveTo(19.9559f, 12.5228f, 20.3344f, 12.9013f, 20.5977f, 13.3572f)
                curveTo(20.9996f, 14.0533f, 21f, 14.9879f, 21f, 16.8572f)
                curveTo(21f, 18.7264f, 20.9996f, 19.661f, 20.5977f, 20.3572f)
                curveTo(20.3344f, 20.8131f, 19.9559f, 21.1916f, 19.5f, 21.4548f)
                curveTo(18.8038f, 21.8568f, 17.8692f, 21.8572f, 16f, 21.8572f)
                horizontalLineTo(8f)
                curveTo(6.13077f, 21.8572f, 5.19615f, 21.8568f, 4.5f, 21.4548f)
                curveTo(4.04408f, 21.1916f, 3.66561f, 20.8131f, 3.40234f, 20.3572f)
                curveTo(3.00042f, 19.661f, 3f, 18.7264f, 3f, 16.8572f)
                curveTo(3f, 14.9879f, 3.00042f, 14.0533f, 3.40234f, 13.3572f)
                curveTo(3.66561f, 12.9013f, 4.04408f, 12.5228f, 4.5f, 12.2595f)
                curveTo(4.88741f, 12.0358f, 5.34881f, 11.9383f, 6.00391f, 11.8943f)
                curveTo(6.00568f, 11.6703f, 6.00663f, 11.4519f, 6.01074f, 11.239f)
                lineTo(6.04004f, 10.2146f)
                curveTo(6.17609f, 6.72035f, 8.5031f, 3.85718f, 12f, 3.85718f)
                lineTo(12.3242f, 3.86597f)
                close()
            }
        }.also { _unlock = it }

    /** `upload.svg` */
    val Upload: ImageVector
        get() = _upload ?: icon("Upload") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.483f, 8.104f)
                lineTo(15.141f, 9.759f)
                curveTo(15.546f, 10.164f, 15.938f, 10.705f, 16.501f, 10.891f)
                curveTo(17.636f, 11.267f, 18.676f, 10.228f, 18.417f, 9.094f)
                curveTo(18.28f, 8.492f, 17.584f, 7.963f, 17.163f, 7.543f)
                lineTo(13.863f, 4.245f)
                curveTo(13.366f, 3.748f, 12.855f, 3.027f, 12.085f, 3.002f)
                curveTo(11.231f, 2.974f, 10.805f, 3.573f, 10.254f, 4.124f)
                lineTo(7.003f, 7.376f)
                curveTo(6.56f, 7.819f, 5.75f, 8.471f, 5.588f, 9.073f)
                curveTo(5.298f, 10.154f, 6.233f, 11.12f, 7.312f, 10.938f)
                curveTo(7.922f, 10.835f, 8.315f, 10.303f, 8.727f, 9.892f)
                lineTo(10.294f, 8.327f)
                lineTo(10.076f, 12.761f)
                curveTo(10.045f, 13.398f, 9.901f, 14.368f, 10.115f, 14.958f)
                curveTo(10.668f, 16.479f, 12.957f, 16.531f, 13.626f, 15.072f)
                curveTo(13.906f, 14.462f, 13.744f, 13.429f, 13.712f, 12.767f)
                lineTo(13.483f, 8.104f)
                close()
                moveTo(18.888f, 20.949f)
                curveTo(20.184f, 20.645f, 20.375f, 18.849f, 19.25f, 18.201f)
                curveTo(18.794f, 17.938f, 18.264f, 18f, 17.759f, 18f)
                lineTo(15.287f, 18.001f)
                lineTo(8.368f, 18.002f)
                lineTo(6.391f, 18.003f)
                curveTo(5.976f, 18.003f, 5.517f, 17.943f, 5.112f, 18.051f)
                curveTo(3.858f, 18.386f, 3.577f, 20.169f, 4.75f, 20.799f)
                curveTo(5.218f, 21.05f, 5.725f, 21f, 6.241f, 21f)
                lineTo(8.713f, 20.999f)
                lineTo(15.632f, 20.998f)
                curveTo(16.282f, 20.998f, 18.4f, 21.063f, 18.888f, 20.949f)
                close()
            }
        }.also { _upload = it }

    /** `user-cross.svg` */
    val UserCross: ImageVector
        get() = _usercross ?: icon("UserCross") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.1273f, 13f)
                curveTo(20.4385f, 12.9998f, 20.7518f, 13.1372f, 20.9876f, 13.373f)
                curveTo(21.2232f, 13.6089f, 21.3609f, 13.9213f, 21.3607f, 14.2324f)
                curveTo(21.3608f, 14.544f, 21.2233f, 14.8295f, 20.9876f, 15.0342f)
                curveTo(20.9347f, 15.0802f, 20.8813f, 15.1268f, 20.8284f, 15.1729f)
                curveTo(20.0589f, 15.842f, 19.2886f, 16.5107f, 18.5189f, 17.1797f)
                curveTo(19.2885f, 17.8487f, 20.059f, 18.5174f, 20.8284f, 19.1865f)
                curveTo(20.8814f, 19.2326f, 20.9347f, 19.2792f, 20.9876f, 19.3252f)
                curveTo(21.2233f, 19.5299f, 21.3609f, 19.8153f, 21.3607f, 20.127f)
                curveTo(21.3608f, 20.438f, 21.2232f, 20.7506f, 20.9876f, 20.9863f)
                curveTo(20.7518f, 21.222f, 20.4384f, 21.3595f, 20.1273f, 21.3594f)
                curveTo(19.8157f, 21.3595f, 19.5301f, 21.2219f, 19.3255f, 20.9863f)
                curveTo(19.2795f, 20.9335f, 19.2328f, 20.88f, 19.1868f, 20.8271f)
                curveTo(18.5181f, 20.058f, 17.8488f, 19.2887f, 17.18f, 18.5195f)
                curveTo(16.5113f, 19.2886f, 15.8428f, 20.0581f, 15.1741f, 20.8271f)
                curveTo(15.1281f, 20.8801f, 15.0815f, 20.9334f, 15.0355f, 20.9863f)
                curveTo(14.8309f, 21.222f, 14.5452f, 21.3594f, 14.2337f, 21.3594f)
                curveTo(13.9226f, 21.3596f, 13.6092f, 21.222f, 13.3734f, 20.9863f)
                curveTo(13.1377f, 20.7506f, 13.0002f, 20.438f, 13.0003f, 20.127f)
                curveTo(13.0001f, 19.8152f, 13.1375f, 19.5299f, 13.3734f, 19.3252f)
                curveTo(13.4264f, 19.2791f, 13.4795f, 19.2326f, 13.5325f, 19.1865f)
                curveTo(14.3019f, 18.5176f, 15.0716f, 17.8486f, 15.8411f, 17.1797f)
                curveTo(15.0717f, 16.5109f, 14.3018f, 15.8418f, 13.5325f, 15.1729f)
                curveTo(13.4797f, 15.1269f, 13.4262f, 15.0801f, 13.3734f, 15.0342f)
                curveTo(13.1377f, 14.8295f, 13.0002f, 14.544f, 13.0003f, 14.2324f)
                curveTo(13.0001f, 13.9212f, 13.1376f, 13.6089f, 13.3734f, 13.373f)
                curveTo(13.6093f, 13.1372f, 13.9224f, 12.9997f, 14.2337f, 13f)
                curveTo(14.5452f, 13f, 14.8309f, 13.1373f, 15.0355f, 13.373f)
                curveTo(15.0814f, 13.4258f, 15.1283f, 13.4795f, 15.1741f, 13.5322f)
                curveTo(15.8426f, 14.301f, 16.5115f, 15.07f, 17.18f, 15.8389f)
                curveTo(17.8487f, 15.0698f, 18.5181f, 14.3013f, 19.1868f, 13.5322f)
                curveTo(19.2328f, 13.4794f, 19.2796f, 13.4259f, 19.3255f, 13.373f)
                curveTo(19.5301f, 13.1373f, 19.8156f, 12.9999f, 20.1273f, 13f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.44074f, 17.9541f)
                curveTo(3.8507f, 15.7993f, 5.50018f, 14.5401f, 7.68684f, 14.7139f)
                curveTo(7.77916f, 14.7213f, 8.0388f, 14.7543f, 8.555f, 14.8193f)
                curveTo(9.40573f, 14.9265f, 10.2603f, 15f, 11.0013f, 15f)
                curveTo(11.0329f, 15f, 11.065f, 14.9973f, 11.097f, 14.9971f)
                curveTo(11.2418f, 15.5536f, 11.5412f, 16.0482f, 11.9437f, 16.4355f)
                lineTo(12.0618f, 16.5439f)
                curveTo(12.0868f, 16.5656f, 12.1126f, 16.5883f, 12.139f, 16.6113f)
                curveTo(12.1651f, 16.6341f, 12.1927f, 16.6579f, 12.22f, 16.6816f)
                curveTo(12.4109f, 16.8476f, 12.6024f, 17.0138f, 12.7933f, 17.1797f)
                curveTo(12.6024f, 17.3456f, 12.4109f, 17.5118f, 12.22f, 17.6777f)
                curveTo(12.1926f, 17.7016f, 12.165f, 17.7253f, 12.139f, 17.748f)
                curveTo(12.1126f, 17.7711f, 12.0868f, 17.7937f, 12.0618f, 17.8154f)
                curveTo(11.415f, 18.3773f, 11.0003f, 19.2019f, 11.0003f, 20.126f)
                curveTo(11.0002f, 20.4292f, 11.0453f, 20.7224f, 11.1263f, 21f)
                horizontalLineTo(5.44367f)
                curveTo(5.31939f, 21f, 5.25592f, 20.9996f, 5.20539f, 20.9971f)
                curveTo(4.07062f, 20.9394f, 3.21224f, 19.9489f, 3.31574f, 18.8174f)
                curveTo(3.32037f, 18.767f, 3.32844f, 18.7051f, 3.34602f, 18.582f)
                curveTo(3.39717f, 18.224f, 3.42356f, 18.0445f, 3.44074f, 17.9541f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.0013f, 3f)
                curveTo(13.7623f, 3.00052f, 16.0013f, 5.2389f, 16.0013f, 8f)
                curveTo(16.0013f, 9.16342f, 15.6014f, 10.2325f, 14.9349f, 11.082f)
                curveTo(14.7102f, 11.0289f, 14.4756f, 11.0011f, 14.2347f, 11.001f)
                horizontalLineTo(14.2327f)
                curveTo(13.3406f, 11.001f, 12.5326f, 11.3858f, 11.9593f, 11.959f)
                curveTo(11.6692f, 12.2493f, 11.4256f, 12.6007f, 11.2572f, 12.9932f)
                curveTo(11.1725f, 12.9974f, 11.087f, 13f, 11.0013f, 13f)
                curveTo(8.23987f, 13f, 6.00129f, 10.7614f, 6.00129f, 8f)
                curveTo(6.00129f, 5.23858f, 8.23987f, 3f, 11.0013f, 3f)
                close()
            }
        }.also { _usercross = it }

    /** `user.svg` */
    val User: ImageVector
        get() = _user ?: icon("User") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(17f, 8f)
                curveTo(17f, 10.7614f, 14.7614f, 13f, 12f, 13f)
                curveTo(9.23858f, 13f, 7f, 10.7614f, 7f, 8f)
                curveTo(7f, 5.23858f, 9.23858f, 3f, 12f, 3f)
                curveTo(14.7614f, 3f, 17f, 5.23858f, 17f, 8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.34542f, 18.5821f)
                curveTo(4.39658f, 18.224f, 4.42215f, 18.0449f, 4.43934f, 17.9545f)
                curveTo(4.8491f, 15.7994f, 6.4989f, 14.5405f, 8.68577f, 14.7142f)
                curveTo(8.77748f, 14.7215f, 9.03624f, 14.7541f, 9.55376f, 14.8193f)
                curveTo(10.4048f, 14.9265f, 11.2587f, 15f, 12f, 15f)
                curveTo(12.7413f, 15f, 13.5952f, 14.9265f, 14.4462f, 14.8193f)
                curveTo(14.9638f, 14.7541f, 15.2225f, 14.7215f, 15.3142f, 14.7142f)
                curveTo(17.5011f, 14.5405f, 19.1509f, 15.7994f, 19.5607f, 17.9545f)
                curveTo(19.5778f, 18.0449f, 19.6034f, 18.224f, 19.6546f, 18.5821f)
                curveTo(19.6722f, 18.7056f, 19.681f, 18.7673f, 19.6857f, 18.8178f)
                curveTo(19.7892f, 19.9495f, 18.9302f, 20.9399f, 17.7953f, 20.9974f)
                curveTo(17.7447f, 21f, 17.6823f, 21f, 17.5575f, 21f)
                horizontalLineTo(6.4425f)
                curveTo(6.31772f, 21f, 6.25533f, 21f, 6.2047f, 20.9974f)
                curveTo(5.06979f, 20.9399f, 4.21082f, 19.9495f, 4.31433f, 18.8178f)
                curveTo(4.31895f, 18.7673f, 4.32777f, 18.7056f, 4.34542f, 18.5821f)
                close()
            }
        }.also { _user = it }

    /** `users.svg` */
    val Users: ImageVector
        get() = _users ?: icon("Users") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.398f, 5.44f)
                curveTo(14.688f, 7.174f, 15.075f, 9.199f, 14.336f, 11.258f)
                curveTo(14.833f, 11.489f, 15.358f, 11.62f, 15.908f, 11.62f)
                curveTo(16.388f, 11.62f, 16.867f, 11.524f, 17.309f, 11.337f)
                curveTo(20.546f, 9.97f, 20.076f, 5.198f, 16.633f, 4.493f)
                curveTo(16.156f, 4.395f, 15.659f, 4.395f, 15.182f, 4.493f)
                curveTo(14.502f, 4.632f, 13.903f, 4.97f, 13.398f, 5.44f)
                close()
                moveTo(12.285f, 7.388f)
                curveTo(11.312f, 5.442f, 8.861f, 4.626f, 6.916f, 5.603f)
                curveTo(4.972f, 6.579f, 4.153f, 9.024f, 5.131f, 10.972f)
                curveTo(6.107f, 12.916f, 8.552f, 13.735f, 10.5f, 12.757f)
                curveTo(12.446f, 11.78f, 13.259f, 9.337f, 12.285f, 7.388f)
                close()
                moveTo(13.507f, 12.853f)
                curveTo(14.981f, 13.434f, 16.083f, 14.561f, 16.55f, 16.09f)
                curveTo(16.68f, 16.514f, 16.749f, 16.943f, 16.814f, 17.38f)
                lineTo(19.14f, 17.379f)
                curveTo(19.684f, 17.379f, 20.238f, 17.452f, 20.732f, 17.185f)
                curveTo(21.326f, 16.865f, 21.501f, 16.206f, 21.41f, 15.586f)
                curveTo(21.256f, 14.541f, 20.879f, 13.618f, 19.876f, 13.128f)
                curveTo(18.921f, 12.662f, 17.913f, 12.925f, 16.908f, 13.012f)
                curveTo(15.762f, 13.112f, 14.644f, 12.989f, 13.507f, 12.853f)
                close()
                moveTo(2.603f, 18.38f)
                curveTo(2.663f, 18.65f, 2.823f, 18.91f, 3.015f, 19.105f)
                curveTo(3.525f, 19.622f, 4.17f, 19.579f, 4.843f, 19.579f)
                lineTo(10.34f, 19.578f)
                lineTo(11.34f, 19.578f)
                lineTo(12.589f, 19.578f)
                curveTo(12.872f, 19.578f, 13.176f, 19.611f, 13.456f, 19.568f)
                curveTo(14.239f, 19.448f, 14.796f, 18.845f, 14.861f, 18.058f)
                curveTo(14.885f, 17.765f, 14.81f, 17.44f, 14.758f, 17.153f)
                curveTo(14.684f, 16.747f, 14.543f, 16.348f, 14.333f, 15.992f)
                curveTo(13.756f, 15.013f, 12.695f, 14.511f, 11.576f, 14.54f)
                curveTo(11.017f, 14.554f, 10.46f, 14.67f, 9.903f, 14.719f)
                curveTo(9.035f, 14.796f, 8.182f, 14.78f, 7.315f, 14.697f)
                curveTo(6.483f, 14.618f, 5.661f, 14.43f, 4.834f, 14.655f)
                curveTo(3.583f, 14.995f, 2.818f, 16.078f, 2.632f, 17.323f)
                curveTo(2.578f, 17.684f, 2.523f, 18.018f, 2.603f, 18.38f)
                close()
            }
        }.also { _users = it }

    /** `vertical-grid.svg` */
    val VerticalGrid: ImageVector
        get() = _verticalgrid ?: icon("VerticalGrid") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6f, 12.5f)
                curveTo(6.63347f, 12.5f, 7.12363f, 12.5766f, 7.48047f, 12.666f)
                curveTo(7.97556f, 12.7902f, 8.28836f, 13.2211f, 8.35156f, 13.7275f)
                curveTo(8.42403f, 14.3084f, 8.5f, 15.222f, 8.5f, 16.5f)
                curveTo(8.5f, 17.778f, 8.42403f, 18.6916f, 8.35156f, 19.2725f)
                curveTo(8.28836f, 19.7789f, 7.97556f, 20.2098f, 7.48047f, 20.334f)
                curveTo(7.12363f, 20.4234f, 6.63347f, 20.5f, 6f, 20.5f)
                curveTo(5.36653f, 20.5f, 4.87637f, 20.4234f, 4.51953f, 20.334f)
                curveTo(4.02444f, 20.2098f, 3.71164f, 19.7789f, 3.64844f, 19.2725f)
                curveTo(3.57597f, 18.6916f, 3.5f, 17.778f, 3.5f, 16.5f)
                curveTo(3.5f, 15.222f, 3.57597f, 14.3084f, 3.64844f, 13.7275f)
                curveTo(3.71164f, 13.2211f, 4.02444f, 12.7902f, 4.51953f, 12.666f)
                curveTo(4.87637f, 12.5766f, 5.36653f, 12.5f, 6f, 12.5f)
                close()
                moveTo(12f, 12.5f)
                curveTo(12.6335f, 12.5f, 13.1236f, 12.5766f, 13.4805f, 12.666f)
                curveTo(13.9756f, 12.7902f, 14.2884f, 13.2211f, 14.3516f, 13.7275f)
                curveTo(14.424f, 14.3084f, 14.5f, 15.222f, 14.5f, 16.5f)
                curveTo(14.5f, 17.778f, 14.424f, 18.6916f, 14.3516f, 19.2725f)
                curveTo(14.2884f, 19.7789f, 13.9756f, 20.2098f, 13.4805f, 20.334f)
                curveTo(13.1236f, 20.4234f, 12.6335f, 20.5f, 12f, 20.5f)
                curveTo(11.3665f, 20.5f, 10.8764f, 20.4234f, 10.5195f, 20.334f)
                curveTo(10.0244f, 20.2098f, 9.71164f, 19.7789f, 9.64844f, 19.2725f)
                curveTo(9.57597f, 18.6916f, 9.5f, 17.778f, 9.5f, 16.5f)
                curveTo(9.5f, 15.222f, 9.57597f, 14.3084f, 9.64844f, 13.7275f)
                curveTo(9.71164f, 13.2211f, 10.0244f, 12.7902f, 10.5195f, 12.666f)
                curveTo(10.8764f, 12.5766f, 11.3665f, 12.5f, 12f, 12.5f)
                close()
                moveTo(18f, 12.5f)
                curveTo(18.6335f, 12.5f, 19.1236f, 12.5766f, 19.4805f, 12.666f)
                curveTo(19.9756f, 12.7902f, 20.2884f, 13.2211f, 20.3516f, 13.7275f)
                curveTo(20.424f, 14.3084f, 20.5f, 15.222f, 20.5f, 16.5f)
                curveTo(20.5f, 17.778f, 20.424f, 18.6916f, 20.3516f, 19.2725f)
                curveTo(20.2884f, 19.7789f, 19.9756f, 20.2098f, 19.4805f, 20.334f)
                curveTo(19.1236f, 20.4234f, 18.6335f, 20.5f, 18f, 20.5f)
                curveTo(17.3665f, 20.5f, 16.8764f, 20.4234f, 16.5195f, 20.334f)
                curveTo(16.0244f, 20.2098f, 15.7116f, 19.7789f, 15.6484f, 19.2725f)
                curveTo(15.576f, 18.6916f, 15.5f, 17.778f, 15.5f, 16.5f)
                curveTo(15.5f, 15.222f, 15.576f, 14.3084f, 15.6484f, 13.7275f)
                curveTo(15.7116f, 13.2211f, 16.0244f, 12.7902f, 16.5195f, 12.666f)
                curveTo(16.8764f, 12.5766f, 17.3665f, 12.5f, 18f, 12.5f)
                close()
                moveTo(6f, 3.5f)
                curveTo(6.63347f, 3.5f, 7.12363f, 3.57656f, 7.48047f, 3.66602f)
                curveTo(7.97556f, 3.79017f, 8.28836f, 4.22105f, 8.35156f, 4.72754f)
                curveTo(8.42403f, 5.30839f, 8.5f, 6.22199f, 8.5f, 7.5f)
                curveTo(8.5f, 8.77801f, 8.42403f, 9.69161f, 8.35156f, 10.2725f)
                curveTo(8.28836f, 10.7789f, 7.97556f, 11.2098f, 7.48047f, 11.334f)
                curveTo(7.12363f, 11.4234f, 6.63347f, 11.5f, 6f, 11.5f)
                curveTo(5.36653f, 11.5f, 4.87637f, 11.4234f, 4.51953f, 11.334f)
                curveTo(4.02444f, 11.2098f, 3.71164f, 10.7789f, 3.64844f, 10.2725f)
                curveTo(3.57597f, 9.69161f, 3.5f, 8.77801f, 3.5f, 7.5f)
                curveTo(3.5f, 6.22199f, 3.57597f, 5.30839f, 3.64844f, 4.72754f)
                curveTo(3.71164f, 4.22105f, 4.02444f, 3.79017f, 4.51953f, 3.66602f)
                curveTo(4.87637f, 3.57656f, 5.36653f, 3.5f, 6f, 3.5f)
                close()
                moveTo(12f, 3.5f)
                curveTo(12.6335f, 3.5f, 13.1236f, 3.57656f, 13.4805f, 3.66602f)
                curveTo(13.9756f, 3.79017f, 14.2884f, 4.22105f, 14.3516f, 4.72754f)
                curveTo(14.424f, 5.30839f, 14.5f, 6.22199f, 14.5f, 7.5f)
                curveTo(14.5f, 8.77801f, 14.424f, 9.69161f, 14.3516f, 10.2725f)
                curveTo(14.2884f, 10.7789f, 13.9756f, 11.2098f, 13.4805f, 11.334f)
                curveTo(13.1236f, 11.4234f, 12.6335f, 11.5f, 12f, 11.5f)
                curveTo(11.3665f, 11.5f, 10.8764f, 11.4234f, 10.5195f, 11.334f)
                curveTo(10.0244f, 11.2098f, 9.71164f, 10.7789f, 9.64844f, 10.2725f)
                curveTo(9.57597f, 9.69161f, 9.5f, 8.77801f, 9.5f, 7.5f)
                curveTo(9.5f, 6.22199f, 9.57597f, 5.30839f, 9.64844f, 4.72754f)
                curveTo(9.71164f, 4.22105f, 10.0244f, 3.79017f, 10.5195f, 3.66602f)
                curveTo(10.8764f, 3.57656f, 11.3665f, 3.5f, 12f, 3.5f)
                close()
                moveTo(18f, 3.5f)
                curveTo(18.6335f, 3.5f, 19.1236f, 3.57656f, 19.4805f, 3.66602f)
                curveTo(19.9756f, 3.79017f, 20.2884f, 4.22105f, 20.3516f, 4.72754f)
                curveTo(20.424f, 5.30839f, 20.5f, 6.22199f, 20.5f, 7.5f)
                curveTo(20.5f, 8.77801f, 20.424f, 9.69161f, 20.3516f, 10.2725f)
                curveTo(20.2884f, 10.7789f, 19.9756f, 11.2098f, 19.4805f, 11.334f)
                curveTo(19.1236f, 11.4234f, 18.6335f, 11.5f, 18f, 11.5f)
                curveTo(17.3665f, 11.5f, 16.8764f, 11.4234f, 16.5195f, 11.334f)
                curveTo(16.0244f, 11.2098f, 15.7116f, 10.7789f, 15.6484f, 10.2725f)
                curveTo(15.576f, 9.69161f, 15.5f, 8.77801f, 15.5f, 7.5f)
                curveTo(15.5f, 6.22199f, 15.576f, 5.30839f, 15.6484f, 4.72754f)
                curveTo(15.7116f, 4.22105f, 16.0244f, 3.79017f, 16.5195f, 3.66602f)
                curveTo(16.8764f, 3.57656f, 17.3665f, 3.5f, 18f, 3.5f)
                close()
            }
        }.also { _verticalgrid = it }

    /** `vertical-video.svg` */
    val VerticalVideo: ImageVector
        get() = _verticalvideo ?: icon("VerticalVideo") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 3f)
                curveTo(13.8198f, 3f, 15.2175f, 3.1807f, 16.2227f, 3.38867f)
                curveTo(17.5361f, 3.66044f, 18.4372f, 4.72608f, 18.6279f, 6.05371f)
                curveTo(18.8166f, 7.36692f, 19f, 9.32993f, 19f, 12f)
                curveTo(19f, 14.6701f, 18.8166f, 16.6331f, 18.6279f, 17.9463f)
                curveTo(18.4372f, 19.2739f, 17.5361f, 20.3396f, 16.2227f, 20.6113f)
                curveTo(15.2175f, 20.8193f, 13.8198f, 21f, 12f, 21f)
                curveTo(10.1802f, 21f, 8.78255f, 20.8193f, 7.77734f, 20.6113f)
                curveTo(6.46392f, 20.3396f, 5.56278f, 19.2739f, 5.37207f, 17.9463f)
                curveTo(5.18344f, 16.6331f, 5f, 14.6701f, 5f, 12f)
                curveTo(5f, 9.32993f, 5.18344f, 7.36692f, 5.37207f, 6.05371f)
                curveTo(5.56278f, 4.72608f, 6.46392f, 3.66044f, 7.77734f, 3.38867f)
                curveTo(8.78255f, 3.1807f, 10.1802f, 3f, 12f, 3f)
                close()
                moveTo(12.7236f, 10.2637f)
                curveTo(11.3775f, 9.47842f, 10.7041f, 9.08584f, 10.2021f, 9.37402f)
                curveTo(9.70021f, 9.66232f, 9.7002f, 10.4415f, 9.7002f, 12f)
                curveTo(9.7002f, 13.5585f, 9.70021f, 14.3377f, 10.2021f, 14.626f)
                curveTo(10.7041f, 14.9142f, 11.3775f, 14.5216f, 12.7236f, 13.7363f)
                curveTo(14.0515f, 12.9617f, 14.7158f, 12.5743f, 14.7158f, 12f)
                curveTo(14.7158f, 11.4257f, 14.0515f, 11.0383f, 12.7236f, 10.2637f)
                close()
            }
        }.also { _verticalvideo = it }

    /** `video.svg` */
    val Video: ImageVector
        get() = _video ?: icon("Video") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.859f, 5.859f)
                curveTo(3.409f, 6.234f, 3.133f, 8.423f, 3.04f, 10.451f)
                curveTo(2.992f, 11.484f, 2.992f, 12.516f, 3.04f, 13.549f)
                curveTo(3.089f, 14.631f, 3.075f, 15.824f, 3.699f, 16.757f)
                curveTo(4.074f, 17.318f, 4.626f, 17.752f, 5.259f, 17.985f)
                curveTo(6.784f, 18.545f, 10.691f, 18.395f, 12.349f, 18.141f)
                curveTo(14.803f, 17.765f, 15.053f, 15.656f, 15.165f, 13.626f)
                curveTo(15.226f, 12.511f, 15.219f, 11.392f, 15.161f, 10.277f)
                curveTo(15.104f, 9.188f, 15.096f, 8.028f, 14.419f, 7.116f)
                curveTo(14.049f, 6.616f, 13.533f, 6.23f, 12.949f, 6.015f)
                curveTo(11.427f, 5.456f, 7.504f, 5.607f, 5.859f, 5.859f)
                close()
                moveTo(16.653f, 10.019f)
                curveTo(16.029f, 10.72f, 16.035f, 13.003f, 16.504f, 13.782f)
                curveTo(16.815f, 14.298f, 17.438f, 14.714f, 17.912f, 15.061f)
                curveTo(18.667f, 15.613f, 20.011f, 16.484f, 20.648f, 15.236f)
                curveTo(20.986f, 14.574f, 20.943f, 13.616f, 20.977f, 12.891f)
                curveTo(21.03f, 11.803f, 21.268f, 8.516f, 19.894f, 8.159f)
                curveTo(19.592f, 8.08f, 19.27f, 8.1f, 18.99f, 8.244f)
                curveTo(18.613f, 8.438f, 18.253f, 8.689f, 17.912f, 8.939f)
                curveTo(17.474f, 9.26f, 17.015f, 9.613f, 16.653f, 10.019f)
                close()
            }
        }.also { _video = it }

    /** `volume-cross.svg` */
    val VolumeCross: ImageVector
        get() = _volumecross ?: icon("VolumeCross") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.44336f, 3.92197f)
                curveTo(10.1406f, 3.71995f, 10.8927f, 3.91184f, 11.4082f, 4.42295f)
                curveTo(11.9996f, 5.00971f, 12f, 6.84994f, 12f, 10.5294f)
                verticalLineTo(13.4698f)
                curveTo(12f, 17.1496f, 11.9997f, 18.9895f, 11.4082f, 19.5763f)
                curveTo(10.8927f, 20.0876f, 10.1407f, 20.2793f, 9.44336f, 20.0772f)
                curveTo(8.71928f, 19.8673f, 7.92884f, 18.525f, 6.47949f, 15.878f)
                curveTo(6.18343f, 15.3373f, 5.61645f, 15.0001f, 5f, 15.0001f)
                curveTo(4.06814f, 15.0001f, 3.60191f, 15f, 3.23438f, 14.8478f)
                curveTo(2.74458f, 14.6448f, 2.35536f, 14.2555f, 2.15234f, 13.7657f)
                curveTo(2.00012f, 13.3982f, 2f, 12.9318f, 2f, 12.0001f)
                curveTo(2f, 11.0683f, 2.00013f, 10.602f, 2.15234f, 10.2345f)
                curveTo(2.35529f, 9.74458f, 2.74452f, 9.35545f, 3.23438f, 9.15244f)
                curveTo(3.60192f, 9.0002f, 4.06812f, 9.00009f, 5f, 9.00009f)
                curveTo(5.61642f, 9.00009f, 6.18343f, 8.66283f, 6.47949f, 8.12216f)
                curveTo(7.92894f, 5.47486f, 8.71924f, 4.13181f, 9.44336f, 3.92197f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.5586f, 8.00009f)
                curveTo(20.8698f, 7.99989f, 21.1837f, 8.13884f, 21.4209f, 8.37607f)
                curveTo(21.658f, 8.61333f, 21.7962f, 8.92718f, 21.7959f, 9.23838f)
                curveTo(21.796f, 9.54994f, 21.6579f, 9.83395f, 21.4209f, 10.0372f)
                curveTo(21.3719f, 10.0793f, 21.3224f, 10.1221f, 21.2734f, 10.1642f)
                curveTo(20.5826f, 10.7576f, 19.8912f, 11.3509f, 19.2002f, 11.9444f)
                curveTo(19.8912f, 12.5379f, 20.5826f, 13.1313f, 21.2734f, 13.7247f)
                curveTo(21.3225f, 13.7669f, 21.3718f, 13.8095f, 21.4209f, 13.8517f)
                curveTo(21.658f, 14.055f, 21.7961f, 14.3388f, 21.7959f, 14.6505f)
                curveTo(21.7961f, 14.9616f, 21.6579f, 15.2756f, 21.4209f, 15.5128f)
                curveTo(21.1837f, 15.7498f, 20.8697f, 15.889f, 20.5586f, 15.8888f)
                curveTo(20.2468f, 15.889f, 19.9621f, 15.75f, 19.7588f, 15.5128f)
                curveTo(19.7167f, 15.4638f, 19.6749f, 15.4143f, 19.6328f, 15.3653f)
                curveTo(19.0392f, 14.6742f, 18.4453f, 13.9831f, 17.8516f, 13.2921f)
                curveTo(17.2579f, 13.9829f, 16.6648f, 14.6744f, 16.0713f, 15.3653f)
                curveTo(16.0292f, 15.4143f, 15.9874f, 15.4638f, 15.9453f, 15.5128f)
                curveTo(15.742f, 15.75f, 15.4573f, 15.889f, 15.1455f, 15.8888f)
                curveTo(14.8344f, 15.889f, 14.5204f, 15.7499f, 14.2832f, 15.5128f)
                curveTo(14.0462f, 15.2756f, 13.908f, 14.9616f, 13.9082f, 14.6505f)
                curveTo(13.908f, 14.3388f, 14.0462f, 14.055f, 14.2832f, 13.8517f)
                curveTo(14.3323f, 13.8095f, 14.3816f, 13.7669f, 14.4307f, 13.7247f)
                curveTo(15.1213f, 13.1314f, 15.8121f, 12.5378f, 16.5029f, 11.9444f)
                curveTo(15.8121f, 11.3511f, 15.1213f, 10.7574f, 14.4307f, 10.1642f)
                curveTo(14.3817f, 10.1221f, 14.3322f, 10.0793f, 14.2832f, 10.0372f)
                curveTo(14.0462f, 9.83395f, 13.9081f, 9.54994f, 13.9082f, 9.23838f)
                curveTo(13.9079f, 8.92719f, 14.0461f, 8.61333f, 14.2832f, 8.37607f)
                curveTo(14.5204f, 8.13884f, 14.8343f, 7.99989f, 15.1455f, 8.00009f)
                curveTo(15.4573f, 7.99987f, 15.742f, 8.13882f, 15.9453f, 8.37607f)
                curveTo(15.9873f, 8.42497f, 16.0293f, 8.47463f, 16.0713f, 8.52353f)
                curveTo(16.6646f, 9.21431f, 17.2581f, 9.90511f, 17.8516f, 10.5958f)
                curveTo(18.4452f, 9.90495f, 19.0393f, 9.21447f, 19.6328f, 8.52353f)
                curveTo(19.6748f, 8.47464f, 19.7168f, 8.42497f, 19.7588f, 8.37607f)
                curveTo(19.9621f, 8.13884f, 20.2468f, 7.99988f, 20.5586f, 8.00009f)
                close()
            }
        }.also { _volumecross = it }

    /** `volume-half.svg` */
    val VolumeHalf: ImageVector
        get() = _volumehalf ?: icon("VolumeHalf") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.44336f, 3.92188f)
                curveTo(10.1406f, 3.71986f, 10.8927f, 3.91175f, 11.4082f, 4.42285f)
                curveTo(11.9997f, 5.00957f, 12f, 6.84976f, 12f, 10.5293f)
                verticalLineTo(13.4697f)
                curveTo(12f, 17.1496f, 11.9997f, 18.9894f, 11.4082f, 19.5762f)
                curveTo(10.8927f, 20.0875f, 10.1408f, 20.2792f, 9.44336f, 20.0772f)
                curveTo(8.71927f, 19.8672f, 7.92887f, 18.5249f, 6.47949f, 15.8779f)
                curveTo(6.18343f, 15.3372f, 5.61645f, 15f, 5f, 15f)
                curveTo(4.06812f, 15f, 3.60192f, 14.9999f, 3.23438f, 14.8477f)
                curveTo(2.74455f, 14.6447f, 2.35536f, 14.2554f, 2.15234f, 13.7656f)
                curveTo(2.00012f, 13.3981f, 2f, 12.9317f, 2f, 12f)
                curveTo(2f, 11.0681f, 2.0001f, 10.6019f, 2.15234f, 10.2344f)
                curveTo(2.3553f, 9.74447f, 2.7445f, 9.35536f, 3.23438f, 9.15235f)
                curveTo(3.60192f, 9.00011f, 4.06812f, 9f, 5f, 9f)
                curveTo(5.61645f, 9f, 6.18344f, 8.66278f, 6.47949f, 8.12207f)
                curveTo(7.92896f, 5.47474f, 8.71923f, 4.1317f, 9.44336f, 3.92188f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.2559f, 7.9961f)
                curveTo(14.8105f, 7.585f, 15.5928f, 7.70126f, 16.0039f, 8.25586f)
                curveTo(16.785f, 9.30963f, 17.25f, 10.602f, 17.25f, 12f)
                curveTo(17.25f, 13.398f, 16.785f, 14.6904f, 16.0039f, 15.7441f)
                curveTo(15.5928f, 16.2987f, 14.8104f, 16.4149f, 14.2559f, 16.0039f)
                curveTo(13.7013f, 15.5928f, 13.5851f, 14.8105f, 13.9961f, 14.2559f)
                curveTo(14.4756f, 13.6089f, 14.75f, 12.8328f, 14.75f, 12f)
                curveTo(14.75f, 11.1672f, 14.4756f, 10.3911f, 13.9961f, 9.74414f)
                curveTo(13.585f, 9.18955f, 13.7013f, 8.40721f, 14.2559f, 7.9961f)
                close()
            }
        }.also { _volumehalf = it }

    /** `volume-no.svg` */
    val VolumeNo: ImageVector
        get() = _volumeno ?: icon("VolumeNo") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.44336f, 3.92188f)
                curveTo(10.1406f, 3.71986f, 10.8927f, 3.91175f, 11.4082f, 4.42285f)
                curveTo(11.9997f, 5.00957f, 12f, 6.84976f, 12f, 10.5293f)
                verticalLineTo(13.4697f)
                curveTo(12f, 17.1496f, 11.9997f, 18.9894f, 11.4082f, 19.5762f)
                curveTo(10.8927f, 20.0875f, 10.1408f, 20.2792f, 9.44336f, 20.0772f)
                curveTo(8.71927f, 19.8672f, 7.92887f, 18.5249f, 6.47949f, 15.8779f)
                curveTo(6.18343f, 15.3372f, 5.61645f, 15f, 5f, 15f)
                curveTo(4.06812f, 15f, 3.60192f, 14.9999f, 3.23438f, 14.8477f)
                curveTo(2.74455f, 14.6447f, 2.35536f, 14.2554f, 2.15234f, 13.7656f)
                curveTo(2.00012f, 13.3981f, 2f, 12.9317f, 2f, 12f)
                curveTo(2f, 11.0681f, 2.0001f, 10.6019f, 2.15234f, 10.2344f)
                curveTo(2.3553f, 9.74447f, 2.7445f, 9.35536f, 3.23438f, 9.15235f)
                curveTo(3.60192f, 9.00011f, 4.06812f, 9f, 5f, 9f)
                curveTo(5.61645f, 9f, 6.18344f, 8.66278f, 6.47949f, 8.12207f)
                curveTo(7.92896f, 5.47474f, 8.71923f, 4.1317f, 9.44336f, 3.92188f)
                close()
            }
        }.also { _volumeno = it }

    /** `volume.svg` */
    val Volume: ImageVector
        get() = _volume ?: icon("Volume") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.44336f, 3.92188f)
                curveTo(10.1406f, 3.71986f, 10.8927f, 3.91175f, 11.4082f, 4.42285f)
                curveTo(11.9997f, 5.00957f, 12f, 6.84976f, 12f, 10.5293f)
                verticalLineTo(13.4697f)
                curveTo(12f, 17.1496f, 11.9997f, 18.9894f, 11.4082f, 19.5762f)
                curveTo(10.8927f, 20.0875f, 10.1408f, 20.2792f, 9.44336f, 20.0772f)
                curveTo(8.71927f, 19.8672f, 7.92887f, 18.5249f, 6.47949f, 15.8779f)
                curveTo(6.18343f, 15.3372f, 5.61645f, 15f, 5f, 15f)
                curveTo(4.06812f, 15f, 3.60192f, 14.9999f, 3.23438f, 14.8477f)
                curveTo(2.74455f, 14.6447f, 2.35536f, 14.2554f, 2.15234f, 13.7656f)
                curveTo(2.00012f, 13.3981f, 2f, 12.9317f, 2f, 12f)
                curveTo(2f, 11.0681f, 2.0001f, 10.6019f, 2.15234f, 10.2344f)
                curveTo(2.3553f, 9.74447f, 2.7445f, 9.35536f, 3.23438f, 9.15235f)
                curveTo(3.60192f, 9.00011f, 4.06812f, 9f, 5f, 9f)
                curveTo(5.61645f, 9f, 6.18344f, 8.66278f, 6.47949f, 8.12207f)
                curveTo(7.92896f, 5.47474f, 8.71923f, 4.1317f, 9.44336f, 3.92188f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.2559f, 4.9961f)
                curveTo(18.8105f, 4.585f, 19.5928f, 4.70126f, 20.0039f, 5.25586f)
                curveTo(21.4153f, 7.16f, 22.25f, 9.4866f, 22.25f, 12f)
                curveTo(22.25f, 14.5134f, 21.4153f, 16.84f, 20.0039f, 18.7441f)
                curveTo(19.5928f, 19.2987f, 18.8104f, 19.4149f, 18.2559f, 19.0039f)
                curveTo(17.7013f, 18.5928f, 17.5851f, 17.8105f, 17.9961f, 17.2559f)
                curveTo(19.106f, 15.7585f, 19.75f, 13.9483f, 19.75f, 12f)
                curveTo(19.75f, 10.0517f, 19.106f, 8.24148f, 17.9961f, 6.74414f)
                curveTo(17.585f, 6.18955f, 17.7013f, 5.40721f, 18.2559f, 4.9961f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.2559f, 7.9961f)
                curveTo(14.8105f, 7.585f, 15.5928f, 7.70126f, 16.0039f, 8.25586f)
                curveTo(16.785f, 9.30963f, 17.25f, 10.602f, 17.25f, 12f)
                curveTo(17.25f, 13.398f, 16.785f, 14.6904f, 16.0039f, 15.7441f)
                curveTo(15.5928f, 16.2987f, 14.8104f, 16.4149f, 14.2559f, 16.0039f)
                curveTo(13.7013f, 15.5928f, 13.5851f, 14.8105f, 13.9961f, 14.2559f)
                curveTo(14.4756f, 13.6089f, 14.75f, 12.8328f, 14.75f, 12f)
                curveTo(14.75f, 11.1672f, 14.4756f, 10.3911f, 13.9961f, 9.74414f)
                curveTo(13.585f, 9.18955f, 13.7013f, 8.40721f, 14.2559f, 7.9961f)
                close()
            }
        }.also { _volume = it }

    /** `walk.svg` */
    val Walk: ImageVector
        get() = _walk ?: icon("Walk") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.9161f, 17.6332f)
                curveTo(20.4491f, 17.5542f, 20.9557f, 17.8f, 21.1701f, 18.2943f)
                curveTo(21.2733f, 18.5325f, 21.3833f, 18.8345f, 21.4835f, 19.2084f)
                curveTo(21.7832f, 20.3266f, 21.1082f, 21.3393f, 19.9992f, 21.6713f)
                curveTo(19.8698f, 21.71f, 19.732f, 21.7484f, 19.5861f, 21.7875f)
                curveTo(19.4402f, 21.8266f, 19.3014f, 21.8618f, 19.1701f, 21.8929f)
                curveTo(18.0438f, 22.1598f, 16.9531f, 21.6213f, 16.6535f, 20.5033f)
                curveTo(16.5532f, 20.1292f, 16.4976f, 19.8121f, 16.4679f, 19.5541f)
                curveTo(16.4064f, 19.0188f, 16.7218f, 18.553f, 17.2228f, 18.3548f)
                curveTo(17.5487f, 18.226f, 17.9869f, 18.0753f, 18.5509f, 17.9242f)
                curveTo(19.1147f, 17.7731f, 19.5695f, 17.6846f, 19.9161f, 17.6332f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.14857f, 12.6332f)
                curveTo(4.4953f, 12.6845f, 4.95074f, 12.7731f, 5.51478f, 12.9242f)
                curveTo(6.07863f, 13.0753f, 6.51701f, 13.226f, 6.8429f, 13.3548f)
                curveTo(7.34377f, 13.553f, 7.65933f, 14.0189f, 7.59779f, 14.5541f)
                curveTo(7.56809f, 14.8121f, 7.51151f, 15.1292f, 7.41126f, 15.5033f)
                curveTo(7.11147f, 16.6212f, 6.02097f, 17.1599f, 4.89466f, 16.8929f)
                curveTo(4.76354f, 16.8618f, 4.62529f, 16.8265f, 4.47962f, 16.7875f)
                curveTo(4.33378f, 16.7484f, 4.19577f, 16.7099f, 4.06654f, 16.6713f)
                curveTo(2.95748f, 16.3393f, 2.28253f, 15.3266f, 2.58216f, 14.2084f)
                curveTo(2.68236f, 13.8345f, 2.79237f, 13.5325f, 2.89564f, 13.2943f)
                curveTo(3.10993f, 12.8001f, 3.61569f, 12.5543f, 4.14857f, 12.6332f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.7042f, 7.29918f)
                curveTo(17.6638f, 6.77421f, 19.4281f, 7.97245f, 20.0148f, 9.91442f)
                curveTo(20.0923f, 10.1709f, 20.1704f, 10.4458f, 20.2492f, 10.7396f)
                curveTo(20.3279f, 11.0335f, 20.398f, 11.3107f, 20.4591f, 11.5716f)
                curveTo(20.922f, 13.5469f, 19.9929f, 15.4675f, 18.0333f, 15.9925f)
                curveTo(16.0739f, 16.5175f, 14.3096f, 15.3191f, 13.7228f, 13.3773f)
                curveTo(13.6453f, 13.1207f, 13.5662f, 12.8451f, 13.4874f, 12.5511f)
                curveTo(13.4087f, 12.2573f, 13.3396f, 11.98f, 13.2785f, 11.7191f)
                curveTo(12.8156f, 9.7439f, 13.7446f, 7.82426f, 15.7042f, 7.29918f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.05091f, 4.91442f)
                curveTo(4.63765f, 2.9724f, 6.40187f, 1.77411f, 8.36146f, 2.29918f)
                curveTo(10.321f, 2.82429f, 11.2501f, 4.74393f, 10.7872f, 6.71911f)
                curveTo(10.7261f, 6.98004f, 10.656f, 7.25725f, 10.5773f, 7.55114f)
                curveTo(10.4985f, 7.84513f, 10.4204f, 8.12068f, 10.3429f, 8.37731f)
                curveTo(9.75613f, 10.3191f, 7.99173f, 11.5174f, 6.03236f, 10.9925f)
                curveTo(4.07277f, 10.4675f, 3.1437f, 8.54685f, 3.60657f, 6.57165f)
                curveTo(3.66771f, 6.31078f, 3.73684f, 6.03341f, 3.81556f, 5.73961f)
                curveTo(3.89429f, 5.44578f, 3.97342f, 5.17093f, 4.05091f, 4.91442f)
                close()
            }
        }.also { _walk = it }

    /** `wifi.svg` */
    val Wifi: ImageVector
        get() = _wifi ?: icon("Wifi") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.35f, 8.708f)
                curveTo(2.308f, 9.612f, 3.926f, 11.228f, 4.759f, 11.121f)
                curveTo(5.394f, 11.04f, 6.101f, 10.257f, 6.664f, 9.925f)
                curveTo(7.207f, 9.604f, 7.776f, 9.332f, 8.366f, 9.11f)
                curveTo(12.05f, 7.725f, 15.689f, 8.602f, 18.739f, 10.924f)
                curveTo(19.353f, 11.392f, 19.914f, 10.972f, 20.363f, 10.524f)
                curveTo(20.776f, 10.112f, 21.158f, 9.722f, 20.93f, 9.101f)
                curveTo(20.562f, 8.099f, 17.453f, 6.649f, 16.45f, 6.292f)
                curveTo(12.05f, 4.723f, 6.891f, 5.636f, 3.35f, 8.708f)
                close()
                moveTo(7.331f, 14.219f)
                curveTo(8.107f, 14.974f, 8.953f, 14.038f, 9.675f, 13.713f)
                curveTo(10.301f, 13.431f, 10.982f, 13.265f, 11.668f, 13.224f)
                curveTo(12.605f, 13.17f, 13.553f, 13.351f, 14.403f, 13.749f)
                curveTo(14.939f, 14f, 15.513f, 14.641f, 16.158f, 14.493f)
                curveTo(16.947f, 14.313f, 18.238f, 12.879f, 17.255f, 12.079f)
                curveTo(15.141f, 10.362f, 12.119f, 9.877f, 9.538f, 10.648f)
                curveTo(8.63f, 10.919f, 5.969f, 11.88f, 6.442f, 13.194f)
                curveTo(6.591f, 13.609f, 7.026f, 13.922f, 7.331f, 14.219f)
                close()
                moveTo(10.417f, 15.386f)
                curveTo(9.115f, 15.992f, 10.203f, 17.089f, 10.775f, 17.662f)
                curveTo(11.295f, 18.183f, 12.004f, 18.879f, 12.712f, 18.176f)
                curveTo(13.162f, 17.729f, 13.981f, 17.188f, 14.141f, 16.542f)
                curveTo(14.579f, 14.766f, 11.334f, 14.959f, 10.417f, 15.386f)
                close()
            }
        }.also { _wifi = it }

}
