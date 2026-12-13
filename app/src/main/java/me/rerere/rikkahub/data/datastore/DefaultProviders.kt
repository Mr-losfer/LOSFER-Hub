package me.rerere.rikkahub.data.datastore

import me.rerere.ai.provider.Modality
import me.rerere.ai.provider.Model
import me.rerere.ai.provider.ModelAbility
import me.rerere.ai.provider.ProviderSetting
import me.rerere.rikkahub.data.losfer.LosferService
import me.rerere.rikkahub.utils.base64Decode
import kotlin.uuid.Uuid

val DEFAULT_AUTO_MODEL_ID = Uuid.parse("b7055fb4-39f9-4042-a88a-0d80ed76cf08")

/** 内置 DeepSeek 提供商，快速入门页的迁移流程会直接跳到它 */
val DEEPSEEK_PROVIDER_ID = Uuid.parse("f099ad5b-ef03-446d-8e78-7e36787f780b")

/** Sean AI 内置提供商，推荐列表里也用同一个 id */
val SEAN_AI_PROVIDER_ID = Uuid.parse("d8a0f36a-4b57-4d6d-9952-cf63bd2fc4e7")

/** Sean AI 官方提供的公开体验 Key，网关侧做了免费限额，不支持余额查询 */
internal val SEAN_AI_TRIAL_API_KEY = "c2stTmpNTnk1RUtLZFNTWWxNR05hSFhKN1NjczJmZDRLUEREYURmaHpjcmVDa0RhYW5J".base64Decode()

/** Sean AI 预置模型，按官方给的顺序排列 */
internal val SEAN_AI_MODELS = listOf(
    Model(
        id = Uuid.parse("cf44fe16-8dd3-4eef-9f8a-f5d1dd6dfa85"),
        modelId = "gemini-3.1-pro",
        displayName = "Gemini 3.1 Pro",
        inputModalities = listOf(Modality.TEXT, Modality.IMAGE),
        outputModalities = listOf(Modality.TEXT),
        abilities = listOf(ModelAbility.TOOL, ModelAbility.REASONING),
    ),
    Model(
        id = Uuid.parse("198ce89f-3ced-46e5-be84-0ad011081a9c"),
        modelId = "deepseek-v4.1-flash",
        displayName = "DeepSeek V4.1 Flash",
        inputModalities = listOf(Modality.TEXT),
        outputModalities = listOf(Modality.TEXT),
        abilities = listOf(ModelAbility.TOOL),
    ),
    Model(
        id = Uuid.parse("76744412-36ac-48a8-9f8c-1c4998ecfe58"),
        modelId = "deepseek-v4-pro",
        displayName = "DeepSeek V4 Pro",
        inputModalities = listOf(Modality.TEXT),
        outputModalities = listOf(Modality.TEXT),
        abilities = listOf(ModelAbility.TOOL, ModelAbility.REASONING),
    ),
    Model(
        id = Uuid.parse("3599ef7a-3e13-4950-aee3-974c1940cf63"),
        modelId = "入梦 Flash",
        displayName = "入梦 Flash",
        inputModalities = listOf(Modality.TEXT, Modality.IMAGE),
        outputModalities = listOf(Modality.TEXT),
        abilities = listOf(ModelAbility.TOOL, ModelAbility.REASONING),
    ),
)

val DEFAULT_PROVIDERS = listOf(
    // LOSFER Hub：内置提供商只有 LOSFER，首次使用即为唯一可选项
    ProviderSetting.OpenAI(
        id = LosferService.LOSFER_PROVIDER_ID,
        name = "LOSFER",
        baseUrl = LosferService.BASE_URL,
        apiKey = "",
        enabled = true,
        builtIn = true,
        description = LOSFER_FULL_DESCRIPTION,
        shortDescription = LOSFER_SHORT_DESCRIPTION,
    ),
)
