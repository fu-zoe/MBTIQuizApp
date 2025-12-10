package com.example.mbtitestapp.utils

import com.example.mbtitestapp.R
import com.example.mbtitestapp.model.MbtiProfile
import com.example.mbtitestapp.model.Question

/**
 * Provides bilingual MBTI questions and metadata.
 */
object Constants {

    const val USER_NAME = "user_name"
    const val MBTI = "mbti_result"

    /**
     * Returns a list of 20 bilingual MBTI questions.
     */
    fun getQuestions(): MutableList<Question> {

        val questions = mutableListOf<Question>()

        // -------------------------------------
        // 1. Extraversion (E) vs Introversion (I)
        // -------------------------------------
        questions.add(
            Question(
                id = 1,
                image = R.drawable.q1,
                questionEn = "How do you feel at social events?",
                questionCn = "在社交活动中你感觉如何？",

                optionOneEn = "Energized and excited",
                optionOneCn = "感到充满能量与兴奋",
                optionOneValue = 'E',

                optionTwoEn = "Comfortable but neutral",
                optionTwoCn = "感到舒适但比较中性",
                optionTwoValue = 'E',

                optionThreeEn = "A bit tired",
                optionThreeCn = "有点累",
                optionThreeValue = 'I',

                optionFourEn = "Drained and overwhelmed",
                optionFourCn = "感觉精力被耗尽",
                optionFourValue = 'I'
            )
        )

        questions.add(
            Question(
                id = 2,
                image = R.drawable.q2,
                questionEn = "What do you prefer on weekends?",
                questionCn = "你周末更喜欢做什么？",

                optionOneEn = "Going out with friends",
                optionOneCn = "和朋友外出",
                optionOneValue = 'E',

                optionTwoEn = "Trying new activities",
                optionTwoCn = "尝试新活动",
                optionTwoValue = 'E',

                optionThreeEn = "Reading at home",
                optionThreeCn = "在家看书",
                optionThreeValue = 'I',

                optionFourEn = "Quiet alone time",
                optionFourCn = "安静地独处时间",
                optionFourValue = 'I'
            )
        )

        // -------------------------------------
        // 2. Sensing (S) vs Intuition (N)
        // -------------------------------------
        questions.add(
            Question(
                id = 3,
                image = R.drawable.q3,
                questionEn = "How do you process information?",
                questionCn = "你通常如何处理信息？",

                optionOneEn = "Through concrete facts",
                optionOneCn = "通过具体事实",
                optionOneValue = 'S',

                optionTwoEn = "Through practical experience",
                optionTwoCn = "通过实践经验",
                optionTwoValue = 'S',

                optionThreeEn = "Through abstract ideas",
                optionThreeCn = "通过抽象概念",
                optionThreeValue = 'N',

                optionFourEn = "Through possibilities",
                optionFourCn = "通过想象与可能性",
                optionFourValue = 'N'
            )
        )

        questions.add(
            Question(
                id = 4,
                image = R.drawable.q4,
                questionEn = "When learning something new:",
                questionCn = "当你学习新东西时：",

                optionOneEn = "I prefer clear instructions",
                optionOneCn = "我喜欢明确的步骤说明",
                optionOneValue = 'S',

                optionTwoEn = "I like practical examples",
                optionTwoCn = "我喜欢实际例子",
                optionTwoValue = 'S',

                optionThreeEn = "I imagine theoretical concepts",
                optionThreeCn = "我会想象理论概念",
                optionThreeValue = 'N',

                optionFourEn = "I connect it to big ideas",
                optionFourCn = "我会把它和大方向联系起来",
                optionFourValue = 'N'
            )
        )

        // -------------------------------------
        // 3. Thinking (T) vs Feeling (F)
        // -------------------------------------
        questions.add(
            Question(
                id = 5,
                image = R.drawable.q5,
                questionEn = "How do you make important decisions?",
                questionCn = "你如何做重要决定？",

                optionOneEn = "Rely on logic",
                optionOneCn = "依靠逻辑",
                optionOneValue = 'T',

                optionTwoEn = "Consider pros and cons",
                optionTwoCn = "分析利弊",
                optionTwoValue = 'T',

                optionThreeEn = "Think about people involved",
                optionThreeCn = "考虑相关人的感受",
                optionThreeValue = 'F',

                optionFourEn = "Follow my heart",
                optionFourCn = "跟随内心感受",
                optionFourValue = 'F'
            )
        )

        questions.add(
            Question(
                id = 6,
                image = R.drawable.q6,
                questionEn = "How do you respond to conflict?",
                questionCn = "遇到冲突时你通常怎么反应？",

                optionOneEn = "Stay objective",
                optionOneCn = "保持客观",
                optionOneValue = 'T',

                optionTwoEn = "Focus on fairness",
                optionTwoCn = "注重公平",
                optionTwoValue = 'T',

                optionThreeEn = "Try to maintain harmony",
                optionThreeCn = "试图维持和谐",
                optionThreeValue = 'F',

                optionFourEn = "Avoid hurting feelings",
                optionFourCn = "避免伤害别人感受",
                optionFourValue = 'F'
            )
        )

        // -------------------------------------
        // 4. Judging (J) vs Perceiving (P)
        // -------------------------------------
        questions.add(
            Question(
                id = 7,
                image = R.drawable.q7,
                questionEn = "How do you prefer to work?",
                questionCn = "你喜欢怎样的工作方式？",

                optionOneEn = "Structured and planned",
                optionOneCn = "结构化、有计划",
                optionOneValue = 'J',

                optionTwoEn = "Organized and orderly",
                optionTwoCn = "井井有条",
                optionTwoValue = 'J',

                optionThreeEn = "Flexible and spontaneous",
                optionThreeCn = "灵活、随性",
                optionThreeValue = 'P',

                optionFourEn = "Go with the flow",
                optionFourCn = "顺其自然",
                optionFourValue = 'P'
            )
        )

        questions.add(
            Question(
                id = 8,
                image = R.drawable.q8,
                questionEn = "How do you handle deadlines?",
                questionCn = "你如何应对截止日期？",

                optionOneEn = "Finish early",
                optionOneCn = "提前完成",
                optionOneValue = 'J',

                optionTwoEn = "Follow schedule strictly",
                optionTwoCn = "严格依照计划",
                optionTwoValue = 'J',

                optionThreeEn = "Work close to the deadline",
                optionThreeCn = "接近截止时才开始",
                optionThreeValue = 'P',

                optionFourEn = "Finish in bursts of energy",
                optionFourCn = "靠灵感爆发完成",
                optionFourValue = 'P'
            )
        )

        // -------------------------------
        // 9. E vs I
        // -------------------------------
        questions.add(
            Question(
                id = 9,
                image = R.drawable.q9,
                questionEn = "How do you feel when meeting new people?",
                questionCn = "遇到新朋友时你通常感觉如何？",

                optionOneEn = "Excited and eager to talk",
                optionOneCn = "兴奋并想主动聊天",
                optionOneValue = 'E',

                optionTwoEn = "Comfortable and open",
                optionTwoCn = "感觉舒服并愿意交流",
                optionTwoValue = 'E',

                optionThreeEn = "A bit shy at first",
                optionThreeCn = "刚开始有点害羞",
                optionThreeValue = 'I',

                optionFourEn = "Prefer observing quietly",
                optionFourCn = "更喜欢安静观察",
                optionFourValue = 'I'
            )
        )

        // -------------------------------
        // 10. S vs N
        // -------------------------------
        questions.add(
            Question(
                id = 10,
                image = R.drawable.q10,
                questionEn = "Which describes your thinking style better?",
                questionCn = "哪种方式更能描述你的思维方式？",

                optionOneEn = "I focus on what I can see and verify",
                optionOneCn = "我专注于能看到和验证的东西",
                optionOneValue = 'S',

                optionTwoEn = "I rely on practical details",
                optionTwoCn = "我依赖实际细节",
                optionTwoValue = 'S',

                optionThreeEn = "I think about future possibilities",
                optionThreeCn = "我会思考未来的可能性",
                optionThreeValue = 'N',

                optionFourEn = "I enjoy imagining new ideas",
                optionFourCn = "我喜欢想象新点子",
                optionFourValue = 'N'
            )
        )

        // -------------------------------
        // 11. T vs F
        // -------------------------------
        questions.add(
            Question(
                id = 11,
                image = R.drawable.q11,
                questionEn = "How do you give feedback to others?",
                questionCn = "你通常怎样给别人反馈？",

                optionOneEn = "Direct and logical",
                optionOneCn = "直接且有逻辑",
                optionOneValue = 'T',

                optionTwoEn = "Objective and straightforward",
                optionTwoCn = "客观且直截了当",
                optionTwoValue = 'T',

                optionThreeEn = "Consider feelings first",
                optionThreeCn = "优先考虑对方感受",
                optionThreeValue = 'F',

                optionFourEn = "Try to be gentle and kind",
                optionFourCn = "尽量温和友善",
                optionFourValue = 'F'
            )
        )

        // -------------------------------
        // 12. J vs P
        // -------------------------------
        questions.add(
            Question(
                id = 12,
                image = R.drawable.q12,
                questionEn = "How do you prefer your daily schedule?",
                questionCn = "你更喜欢怎样的日常安排？",

                optionOneEn = "Well-structured and planned",
                optionOneCn = "结构化且有计划",
                optionOneValue = 'J',

                optionTwoEn = "Clear schedule helps me",
                optionTwoCn = "清晰的日程能帮助我",
                optionTwoValue = 'J',

                optionThreeEn = "Flexible and open-ended",
                optionThreeCn = "灵活且开放式安排",
                optionThreeValue = 'P',

                optionFourEn = "Decide spontaneously",
                optionFourCn = "随时根据情况调整",
                optionFourValue = 'P'
            )
        )

        // -------------------------------
        // 13. E vs I
        // -------------------------------
        questions.add(
            Question(
                id = 13,
                image = R.drawable.q13,
                questionEn = "How do you recharge your energy?",
                questionCn = "你通常如何恢复精力？",

                optionOneEn = "Being around people",
                optionOneCn = "和别人一起相处",
                optionOneValue = 'E',

                optionTwoEn = "Doing fun group activities",
                optionTwoCn = "参加有趣的团体活动",
                optionTwoValue = 'E',

                optionThreeEn = "Staying alone quietly",
                optionThreeCn = "安静地独处",
                optionThreeValue = 'I',

                optionFourEn = "Spending time in my own world",
                optionFourCn = "沉浸在自己的世界里",
                optionFourValue = 'I'
            )
        )

        // -------------------------------
        // 14. S vs N
        // -------------------------------
        questions.add(
            Question(
                id = 14,
                image = R.drawable.q14,
                questionEn = "What do you trust more?",
                questionCn = "你更相信哪一种？",

                optionOneEn = "Solid facts",
                optionOneCn = "可靠的事实",
                optionOneValue = 'S',

                optionTwoEn = "Past experience",
                optionTwoCn = "过去经验",
                optionTwoValue = 'S',

                optionThreeEn = "Abstract theories",
                optionThreeCn = "抽象理论",
                optionThreeValue = 'N',

                optionFourEn = "Intuition or gut feeling",
                optionFourCn = "直觉或预感",
                optionFourValue = 'N'
            )
        )

        // -------------------------------
        // 15. T vs F
        // -------------------------------
        questions.add(
            Question(
                id = 15,
                image = R.drawable.q15,
                questionEn = "What matters more when making choices?",
                questionCn = "做选择时什么对你更重要？",

                optionOneEn = "Logical reasoning",
                optionOneCn = "逻辑推理",
                optionOneValue = 'T',

                optionTwoEn = "Fairness and consistency",
                optionTwoCn = "公平性和一致性",
                optionTwoValue = 'T',

                optionThreeEn = "Maintaining relationships",
                optionThreeCn = "维持关系与和谐",
                optionThreeValue = 'F',

                optionFourEn = "Avoiding emotional harm",
                optionFourCn = "避免情绪上的伤害",
                optionFourValue = 'F'
            )
        )

        // -------------------------------
        // 16. J vs P
        // -------------------------------
        questions.add(
            Question(
                id = 16,
                image = R.drawable.q16,
                questionEn = "How do you approach tasks?",
                questionCn = "你通常如何处理任务？",

                optionOneEn = "Start early and plan ahead",
                optionOneCn = "提前开始并安排好",
                optionOneValue = 'J',

                optionTwoEn = "Prefer predictable steps",
                optionTwoCn = "喜欢可预测的步骤",
                optionTwoValue = 'J',

                optionThreeEn = "Work best under pressure",
                optionThreeCn = "在压力下表现更好",
                optionThreeValue = 'P',

                optionFourEn = "Procrastinate but finish fast",
                optionFourCn = "会拖延但最后快速完成",
                optionFourValue = 'P'
            )
        )

        // -------------------------------
        // 17. E vs I
        // -------------------------------
        questions.add(
            Question(
                id = 17,
                image = R.drawable.q17,
                questionEn = "What's your ideal social setting?",
                questionCn = "你理想的社交方式是？",

                optionOneEn = "Large lively gatherings",
                optionOneCn = "热闹的大型聚会",
                optionOneValue = 'E',

                optionTwoEn = "Group adventures",
                optionTwoCn = "团体探索活动",
                optionTwoValue = 'E',

                optionThreeEn = "Small intimate groups",
                optionThreeCn = "小型、安静的聚会",
                optionThreeValue = 'I',

                optionFourEn = "One-on-one conversations",
                optionFourCn = "一对一的深入交流",
                optionFourValue = 'I'
            )
        )

        // -------------------------------
        // 18. S vs N
        // -------------------------------
        questions.add(
            Question(
                id = 18,
                image = R.drawable.q18,
                questionEn = "What kind of movies do you prefer?",
                questionCn = "你更喜欢哪种电影？",

                optionOneEn = "Realistic stories",
                optionOneCn = "真实故事",
                optionOneValue = 'S',

                optionTwoEn = "Documentaries",
                optionTwoCn = "纪录片",
                optionTwoValue = 'S',

                optionThreeEn = "Fantasy / sci-fi worlds",
                optionThreeCn = "幻想或科幻世界",
                optionThreeValue = 'N',

                optionFourEn = "Deep symbolic stories",
                optionFourCn = "具有象征意义的故事",
                optionFourValue = 'N'
            )
        )

        // -------------------------------
        // 19. T vs F
        // -------------------------------
        questions.add(
            Question(
                id = 19,
                image = R.drawable.q19,
                questionEn = "What motivates you more?",
                questionCn = "什么更能激励你？",

                optionOneEn = "Achieving measurable results",
                optionOneCn = "实现可衡量的成果",
                optionOneValue = 'T',

                optionTwoEn = "Solving complex problems",
                optionTwoCn = "解决复杂问题",
                optionTwoValue = 'T',

                optionThreeEn = "Helping people feel better",
                optionThreeCn = "帮助他人感觉更好",
                optionThreeValue = 'F',

                optionFourEn = "Connecting emotionally",
                optionFourCn = "与人情感连接",
                optionFourValue = 'F'
            )
        )

        // -------------------------------
        // 20. J vs P
        // -------------------------------
        questions.add(
            Question(
                id = 20,
                image = R.drawable.q20,
                questionEn = "How do you prefer your lifestyle?",
                questionCn = "你更喜欢怎样的生活方式？",

                optionOneEn = "Organized with clear rules",
                optionOneCn = "有组织、有明确规则",
                optionOneValue = 'J',

                optionTwoEn = "Predictable and structured",
                optionTwoCn = "可预测且结构清晰",
                optionTwoValue = 'J',

                optionThreeEn = "Flexible and adaptable",
                optionThreeCn = "灵活且可适应",
                optionThreeValue = 'P',

                optionFourEn = "Free-flowing and spontaneous",
                optionFourCn = "自由且随性",
                optionFourValue = 'P'
            )
        )




        return questions
    }

    val mbtiProfiles: Map<String, MbtiProfile> = mapOf(

        // ------------------------------------------------------------------------------------
        // INFP
        // ------------------------------------------------------------------------------------
        "INFP" to MbtiProfile(
            titleEn = "INFP – The Mediator",
            titleCn = "INFP – 调停者",
            descriptionEn = "INFPs are idealistic, empathetic, and guided by their strong values. They seek meaning in everything and strive to make the world better.",
            descriptionCn = "INFP 富有理想主义和同理心，被内在价值观所驱动，追求生命意义，渴望让世界变得更好。",
            strengthsEn = listOf(
                "Empathetic and caring",
                "Creative imagination",
                "Open-minded and flexible"
            ),
            strengthsCn = listOf(
                "具有高度同理心",
                "想象力丰富且富有创意",
                "思想开放、灵活"
            ),
            weaknessesEn = listOf(
                "Easily stressed",
                "Overly idealistic",
                "Struggles with practical tasks"
            ),
            weaknessesCn = listOf(
                "容易紧张焦虑",
                "过度理想化",
                "对实际任务感到吃力"
            ),
            bestMatchEn = "ENFJ or ENTJ",
            bestMatchCn = "ENFJ 或 ENTJ",
            imageRes = R.drawable.mbti_infp
        ),

        // ------------------------------------------------------------------------------------
        // ENFP
        // ------------------------------------------------------------------------------------
        "ENFP" to MbtiProfile(
            titleEn = "ENFP – The Campaigner",
            titleCn = "ENFP – 活动家",
            descriptionEn = "ENFPs are energetic, enthusiastic, and passionate about exploring ideas and possibilities. They bring warmth and creativity everywhere they go.",
            descriptionCn = "ENFP 精力充沛、热情洋溢，对新想法和可能性充满热忱，能够为环境带来活力与创意。",
            strengthsEn = listOf(
                "Strong communication",
                "Highly creative",
                "Natural motivator"
            ),
            strengthsCn = listOf(
                "沟通能力强",
                "极具创意",
                "天生的激励者"
            ),
            weaknessesEn = listOf(
                "Easily distracted",
                "Overthinks possibilities",
                "Difficulty with routine"
            ),
            weaknessesCn = listOf(
                "容易分心",
                "容易过度思考可能性",
                "不喜欢重复性任务"
            ),
            bestMatchEn = "INFJ or INTJ",
            bestMatchCn = "INFJ 或 INTJ",
            imageRes = R.drawable.mbti_enfp
        ),

        // ------------------------------------------------------------------------------------
        // INFJ
        // ------------------------------------------------------------------------------------
        "INFJ" to MbtiProfile(
            titleEn = "INFJ – The Advocate",
            titleCn = "INFJ – 倡导者",
            descriptionEn = "INFJs are insightful, compassionate, and driven by a deep desire to help others. They see patterns and meaning behind events.",
            descriptionCn = "INFJ 富有洞察力与同情心，渴望帮助他人，能够看见事件背后的意义与模式。",
            strengthsEn = listOf(
                "Deep insight",
                "Strong empathy",
                "Inspirational communicator"
            ),
            strengthsCn = listOf(
                "洞察力深刻",
                "高度同理心",
                "具有鼓舞性的沟通能力"
            ),
            weaknessesEn = listOf(
                "Prone to burnout",
                "Overly perfectionistic",
                "Can be overly private"
            ),
            weaknessesCn = listOf(
                "容易精疲力尽",
                "倾向完美主义",
                "可能过于保守隐私"
            ),
            bestMatchEn = "ENFP or ENTP",
            bestMatchCn = "ENFP 或 ENTP",
            imageRes = R.drawable.mbti_infj
        ),

        // ------------------------------------------------------------------------------------
        // ENFJ
        // ------------------------------------------------------------------------------------
        "ENFJ" to MbtiProfile(
            titleEn = "ENFJ – The Protagonist",
            titleCn = "ENFJ – 主人公",
            descriptionEn = "ENFJs are charismatic leaders who inspire others through compassion and a strong sense of purpose.",
            descriptionCn = "ENFJ 富有魅力、善于激励他人，并以强烈的使命感推动自己和身边的人前进。",
            strengthsEn = listOf(
                "Excellent leadership",
                "Strong emotional intelligence",
                "Motivates others"
            ),
            strengthsCn = listOf(
                "出色的领导力",
                "高情商",
                "擅长激励他人"
            ),
            weaknessesEn = listOf(
                "Overly self-sacrificing",
                "Can be controlling",
                "May avoid conflict"
            ),
            weaknessesCn = listOf(
                "容易过度牺牲自己",
                "有时过于掌控",
                "倾向回避冲突"
            ),
            bestMatchEn = "INFP or ISFP",
            bestMatchCn = "INFP 或 ISFP",
            imageRes = R.drawable.mbti_enfj
        ),

        // ------------------------------------------------------------------------------------
        // INTJ
        // ------------------------------------------------------------------------------------
        "INTJ" to MbtiProfile(
            titleEn = "INTJ – The Architect",
            titleCn = "INTJ – 建筑师",
            descriptionEn = "INTJs are strategic, analytical thinkers who value logic and long-term planning.",
            descriptionCn = "INTJ 是战略性强、分析能力出色的人，重视逻辑与长远规划。",
            strengthsEn = listOf(
                "Excellent strategic thinking",
                "Independent and confident",
                "High problem-solving ability"
            ),
            strengthsCn = listOf(
                "擅长战略思考",
                "独立且自信",
                "解决问题能力强"
            ),
            weaknessesEn = listOf(
                "Can be overly critical",
                "Emotionally reserved",
                "Impatient with inefficiency"
            ),
            weaknessesCn = listOf(
                "容易过度批评",
                "情绪表达保守",
                "对低效率缺乏耐心"
            ),
            bestMatchEn = "ENFP or ENTP",
            bestMatchCn = "ENFP 或 ENTP",
            imageRes = R.drawable.mbti_intj
        ),

        // ------------------------------------------------------------------------------------
        // ENTJ
        // ------------------------------------------------------------------------------------
        "ENTJ" to MbtiProfile(
            titleEn = "ENTJ – The Commander",
            titleCn = "ENTJ – 指挥官",
            descriptionEn = "ENTJs are decisive leaders who excel at planning, organizing, and driving progress.",
            descriptionCn = "ENTJ 果断、有组织能力，擅长规划并推动项目向前发展。",
            strengthsEn = listOf(
                "Strong leadership",
                "Highly efficient",
                "Goal-driven"
            ),
            strengthsCn = listOf(
                "领导能力强",
                "非常高效",
                "目标导向"
            ),
            weaknessesEn = listOf(
                "Can be overly blunt",
                "May be impatient",
                "Struggles with emotional sensitivity"
            ),
            weaknessesCn = listOf(
                "可能过于直率",
                "容易不耐烦",
                "对情绪较不敏感"
            ),
            bestMatchEn = "INTP or INFP",
            bestMatchCn = "INTP 或 INFP",
            imageRes = R.drawable.mbti_entj
        ),

        // ------------------------------------------------------------------------------------
        // INTP
        // ------------------------------------------------------------------------------------
        "INTP" to MbtiProfile(
            titleEn = "INTP – The Thinker",
            titleCn = "INTP – 思考者",
            descriptionEn = "INTPs are analytical and curious, always seeking deeper understanding and innovative solutions.",
            descriptionCn = "INTP 好奇心强、善于分析，渴望探索更深层的知识并提出创新解决方案。",
            strengthsEn = listOf(
                "Logical and objective",
                "Innovative ideas",
                "Independent thinker"
            ),
            strengthsCn = listOf(
                "逻辑客观",
                "拥有创新想法",
                "独立思考者"
            ),
            weaknessesEn = listOf(
                "May over-analyze",
                "Struggles with structure",
                "Emotionally distant"
            ),
            weaknessesCn = listOf(
                "容易过度分析",
                "难以适应结构化环境",
                "情感表达疏离"
            ),
            bestMatchEn = "ENTJ or ESTJ",
            bestMatchCn = "ENTJ 或 ESTJ",
            imageRes = R.drawable.mbti_intp
        ),

        // ------------------------------------------------------------------------------------
        // ENTP
        // ------------------------------------------------------------------------------------
        "ENTP" to MbtiProfile(
            titleEn = "ENTP – The Debater",
            titleCn = "ENTP – 辩论家",
            descriptionEn = "ENTPs love exploring ideas, debating concepts, and challenging assumptions.",
            descriptionCn = "ENTP 热爱探索新概念、挑战传统思维，是充满求知欲的辩论者。",
            strengthsEn = listOf(
                "Quick thinker",
                "Innovative problem solver",
                "Charismatic communicator"
            ),
            strengthsCn = listOf(
                "思维敏捷",
                "擅长创新性解决问题",
                "沟通魅力强"
            ),
            weaknessesEn = listOf(
                "Argumentative",
                "Easily bored",
                "May lack follow-through"
            ),
            weaknessesCn = listOf(
                "喜欢争论",
                "容易感到无聊",
                "执行力可能不足"
            ),
            bestMatchEn = "INFJ or INTJ",
            bestMatchCn = "INFJ 或 INTJ",
            imageRes = R.drawable.mbti_entp
        ),

        // ------------------------------------------------------------------------------------
        // ISFP
        // ------------------------------------------------------------------------------------
        "ISFP" to MbtiProfile(
            titleEn = "ISFP – The Adventurer",
            titleCn = "ISFP – 探险家",
            descriptionEn = "ISFPs are gentle, artistic, and spontaneous individuals who enjoy living in the moment.",
            descriptionCn = "ISFP 温柔、艺术气息浓厚，喜欢自发性行为并活在当下。",
            strengthsEn = listOf(
                "Artistic and creative",
                "Kind-hearted",
                "Flexible and open to change"
            ),
            strengthsCn = listOf(
                "富有艺术感与创意",
                "心地善良",
                "灵活且容易接受变化"
            ),
            weaknessesEn = listOf(
                "Conflict-avoidant",
                "Easily overwhelmed",
                "Difficulty planning ahead"
            ),
            weaknessesCn = listOf(
                "回避冲突",
                "容易被压力淹没",
                "难以提前规划"
            ),
            bestMatchEn = "ENFJ or ESFJ",
            bestMatchCn = "ENFJ 或 ESFJ",
            imageRes = R.drawable.mbti_isfp
        ),

        // ------------------------------------------------------------------------------------
        // ESFP
        // ------------------------------------------------------------------------------------
        "ESFP" to MbtiProfile(
            titleEn = "ESFP – The Entertainer",
            titleCn = "ESFP – 表演者",
            descriptionEn = "ESFPs are spontaneous, energetic, and love interacting with people. They make every moment lively.",
            descriptionCn = "ESFP 自发、有活力，喜欢与人互动，总能让环境变得热闹生动。",
            strengthsEn = listOf(
                "Energetic and fun",
                "Strong social skills",
                "Adaptable"
            ),
            strengthsCn = listOf(
                "活力十足",
                "社交能力极强",
                "适应力高"
            ),
            weaknessesEn = listOf(
                "Struggles with long-term planning",
                "Impulsive",
                "Easily bored"
            ),
            weaknessesCn = listOf(
                "长期规划困难",
                "容易冲动",
                "容易厌倦"
            ),
            bestMatchEn = "ISFJ or ISTJ",
            bestMatchCn = "ISFJ 或 ISTJ",
            imageRes = R.drawable.mbti_esfp
        ),

        // ------------------------------------------------------------------------------------
        // ISTP
        // ------------------------------------------------------------------------------------
        "ISTP" to MbtiProfile(
            titleEn = "ISTP – The Virtuoso",
            titleCn = "ISTP – 技艺家",
            descriptionEn = "ISTPs are hands-on problem solvers who love understanding how things work.",
            descriptionCn = "ISTP 是动手型问题解决者，热衷于理解事物的机制。",
            strengthsEn = listOf(
                "Practical problem solver",
                "Calm under pressure",
                "Independent thinker"
            ),
            strengthsCn = listOf(
                "擅长实际问题解决",
                "压力下保持冷静",
                "独立思考"
            ),
            weaknessesEn = listOf(
                "Can be risk-taking",
                "Emotionally detached",
                "May appear unpredictable"
            ),
            weaknessesCn = listOf(
                "可能冒险",
                "情绪表达薄弱",
                "行为可能不稳定"
            ),
            bestMatchEn = "ESTJ or ESFJ",
            bestMatchCn = "ESTJ 或 ESFJ",
            imageRes = R.drawable.mbti_istp
        ),

        // ------------------------------------------------------------------------------------
        // ESTP
        // ------------------------------------------------------------------------------------
        "ESTP" to MbtiProfile(
            titleEn = "ESTP – The Dynamo",
            titleCn = "ESTP – 活力者",
            descriptionEn = "ESTPs are energetic, action-oriented risk-takers who learn best through experience.",
            descriptionCn = "ESTP 精力充沛、偏好行动，是通过经验学习的实干者。",
            strengthsEn = listOf(
                "Confident and bold",
                "Quick decision maker",
                "Strong practical skills"
            ),
            strengthsCn = listOf(
                "自信大胆",
                "决策迅速",
                "实务能力强"
            ),
            weaknessesEn = listOf(
                "Impulsive",
                "May ignore rules",
                "Short-term focus"
            ),
            weaknessesCn = listOf(
                "容易冲动",
                "可能忽视规则",
                "关注短期"
            ),
            bestMatchEn = "ISTJ or ISFJ",
            bestMatchCn = "ISTJ 或 ISFJ",
            imageRes = R.drawable.mbti_estp
        ),

        // ------------------------------------------------------------------------------------
        // ISFJ
        // ------------------------------------------------------------------------------------
        "ISFJ" to MbtiProfile(
            titleEn = "ISFJ – The Defender",
            titleCn = "ISFJ – 守卫者",
            descriptionEn = "ISFJs are warm, dependable, and dedicated to helping others feel supported.",
            descriptionCn = "ISFJ 温暖可靠，致力于照顾他人，让人感到被支持。",
            strengthsEn = listOf(
                "Responsible and loyal",
                "Detail-focused",
                "Supportive"
            ),
            strengthsCn = listOf(
                "负责任且忠诚",
                "关注细节",
                "乐于支持他人"
            ),
            weaknessesEn = listOf(
                "Avoids conflict",
                "May be too self-sacrificing",
                "Dislikes sudden change"
            ),
            weaknessesCn = listOf(
                "回避冲突",
                "可能过度牺牲",
                "不喜欢突然的变化"
            ),
            bestMatchEn = "ESFP or ESTP",
            bestMatchCn = "ESFP 或 ESTP",
            imageRes = R.drawable.mbti_isfj
        ),

        // ------------------------------------------------------------------------------------
        // ESFJ
        // ------------------------------------------------------------------------------------
        "ESFJ" to MbtiProfile(
            titleEn = "ESFJ – The Consul",
            titleCn = "ESFJ – 领事官",
            descriptionEn = "ESFJs are social, caring, and highly tuned to the needs of others.",
            descriptionCn = "ESFJ 重视关系、关怀他人，对他人的需求非常敏感。",
            strengthsEn = listOf(
                "Strong sense of duty",
                "Excellent teamwork",
                "Empathetic"
            ),
            strengthsCn = listOf(
                "责任感强",
                "擅长团队合作",
                "富有同理心"
            ),
            weaknessesEn = listOf(
                "Sensitive to criticism",
                "May become controlling",
                "Rigid with rules"
            ),
            weaknessesCn = listOf(
                "对批评敏感",
                "可能过度控制",
                "偏好规则较严格"
            ),
            bestMatchEn = "ISFP or ISTP",
            bestMatchCn = "ISFP 或 ISTP",
            imageRes = R.drawable.mbti_esfj
        ),

        // ------------------------------------------------------------------------------------
        // ISTJ
        // ------------------------------------------------------------------------------------
        "ISTJ" to MbtiProfile(
            titleEn = "ISTJ – The Logistician",
            titleCn = "ISTJ – 物流师",
            descriptionEn = "ISTJs are reliable, organized, and responsible individuals who value structure and clarity.",
            descriptionCn = "ISTJ 可靠、有条理、责任感强，重视结构与清晰性。",
            strengthsEn = listOf(
                "Highly responsible",
                "Detail-oriented",
                "Strong discipline"
            ),
            strengthsCn = listOf(
                "非常负责",
                "注重细节",
                "纪律性强"
            ),
            weaknessesEn = listOf(
                "Stubborn",
                "May struggle with emotions",
                "Dislikes unpredictability"
            ),
            weaknessesCn = listOf(
                "可能固执",
                "难以处理情绪议题",
                "不喜欢不可预测性"
            ),
            bestMatchEn = "ESFP or ESTP",
            bestMatchCn = "ESFP 或 ESTP",
            imageRes = R.drawable.mbti_istj
        ),

        // ------------------------------------------------------------------------------------
        // ESTJ
        // ------------------------------------------------------------------------------------
        "ESTJ" to MbtiProfile(
            titleEn = "ESTJ – The Executive",
            titleCn = "ESTJ – 管理者",
            descriptionEn = "ESTJs are organized, strong-willed leaders who value tradition, structure, and efficiency.",
            descriptionCn = "ESTJ 有组织、有执行力，重视传统、结构与效率。",
            strengthsEn = listOf(
                "Clear communication",
                "Strong leadership",
                "Excellent organization"
            ),
            strengthsCn = listOf(
                "沟通清晰",
                "领导能力强",
                "组织力优秀"
            ),
            weaknessesEn = listOf(
                "May be inflexible",
                "Can be judgmental",
                "Dislikes inefficiency"
            ),
            weaknessesCn = listOf(
                "可能缺乏弹性",
                "容易批判他人",
                "无法忍受低效率"
            ),
            bestMatchEn = "ISTP or INTP",
            bestMatchCn = "ISTP 或 INTP",
            imageRes = R.drawable.mbti_estj
        )
    )
}

