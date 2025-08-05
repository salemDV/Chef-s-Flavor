package com.example.chefsflavor.Modle

import kotlinx.serialization.Serializable

@Serializable
data class RecipesResponse(
    val recipes: List<RecipesData>
)
@Serializable
data class RecipesData (
    val id: Int,
    val title: String,
    val image: String,
    //الوقت
    val readyInMinutes: Int,
    //رابط المصدر الاصلي للوصفة
    val sourceUrl: String,
    //وصف مختصر
    val summary: String,
    //اسم مصدر الوصف
    val sourceName: String,
    //نص التعليمات
    val instructions: String,
    //قائمة المكونات المفصلة
    val extendedIngredients: List<ExtendedIngredients>,
    //تعليمات الطهي المقسمة لخطوات
    val analyzedInstructions: List<AnalyzedInstructions>,
    // التقييم
    val aggregateLikes: Int?

//    val imageType: String,
//    val usedIngredientCount: Int,
//    val missedIngredientCount: Int,

    )
@Serializable
data class ExtendedIngredients (
    val id: Int,
    //اسم المكون
    val name: String,
    //الكمية
    val amount: Float,
    // النص الكامل مثل "100g milk".
    val original: String,
    //صورة المكون
    val image: String?,
    //وحدة القياس
    val unit: String,)
@Serializable
data class AnalyzedInstructions(
    //اسم مجموعة الخطوات
    val name: String,
   val steps: List<Step>
)
@Serializable
data class Step(
    //رقم الخطوة
    val number: Int,
    //نص الخطوة
    val step: String,
   // val instructions: String?

)