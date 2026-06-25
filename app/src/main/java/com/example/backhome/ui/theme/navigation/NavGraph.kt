package com.example.backhome.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.backhome.ui.theme.auth.EmailVerificationScreen
import com.example.backhome.ui.theme.auth.ForgetPasswordScreen
import com.example.backhome.ui.theme.auth.LoginScreen
import com.example.backhome.ui.theme.auth.RegisterScreen
import com.example.backhome.ui.theme.Home.HomeScreen
import com.example.backhome.ui.theme.search.SearchScreen
import com.example.backhome.ui.theme.favorite.FavoriteScreen
import com.example.backhome.ui.theme.details.DetailsScreen // 👈 تأكد من استيراد شاشة التفاصيل الحقيقية عندك
import com.example.backhome.data.model.samplePets // 👈 استيراد قائمة الحيوانات الجاهزة
import com.example.lostpets.ui.theme.splash.SplashScreen // 👈 استيراد شاشة الـ Splash

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route // 🚀 البداية من شاشة الـ Splash
    ) {
        // 0. شاشة الـ Splash Screen
        composable(route = Screen.Splash.route) {
            SplashScreen(
                onTimeout = {
                    // بعد انتهاء الـ 2 ثانية، الانتقال لشاشة الـ Login وحذف الـ Splash من الـ Backstack
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // 1. شاشة تسجيل الدخول (Login)
        composable(route = Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onForgotPassword = { navController.navigate(Screen.ForgotPassword.route) }
            )
        }

        // 2. شاشة إنشاء حساب جديد (Register)
        composable(route = Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.EmailVerification.route)
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // 3. شاشة استعادة كلمة المرور (Forgot Password)
        composable(route = Screen.ForgotPassword.route) {
            ForgetPasswordScreen(
                onNavigateBackToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // 4. شاشة تأكيد الحساب/الإيميل (Email Verification)
        composable(route = Screen.EmailVerification.route) {
            EmailVerificationScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // -------------------------------------------------------------
        // الشاشات الرئيسية للتطبيق (مربوطة بالـ Bottom NavBar)

        // 5. الشاشة الرئيسية (Home)
        composable(route = Screen.Home.route) {
            HomeScreen(
                pets = samplePets,
                onPetClick = { pet ->
                    // الانتقال لشاشة التفاصيل وتمرير الـ id الخاص بالـ pet
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        // 6. شاشة البحث (Search)
        composable(route = Screen.Search.route) {
            SearchScreen(
                results = samplePets,
                isLoading = false,
                onPetClick = { pet ->
                    // الانتقال لشاشة التفاصيل وتمرير الـ id الخاص بالـ pet
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        // 7. شاشة المفضلة (Favorites)
        composable(route = Screen.Favorites.route) {
            FavoriteScreen(
                onPetClick = { pet ->
                    // الانتقال لشاشة التفاصيل وتمرير الـ id الخاص بالـ pet
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        // -------------------------------------------------------------
        // شاشة تفاصيل الحيوان (Details Screen)

        // 8. شاشة التفاصيل واستقبال الـ dynamic petId
        composable(route = Screen.Details.route) { backStackEntry ->
            // جلب الـ petId اللي مبعوت في الـ الـ URL/Route
            val petId = backStackEntry.arguments?.getString("petId")

            // البحث عن كائن الـ Pet المطابق للـ id في قائمة الـ samplePets
            val selectedPet = samplePets.find { it.id == petId }

            if (selectedPet != null) {
                DetailsScreen(
                    pet = selectedPet,
                    onBackClick = {
                        // الرجوع للشاشة السابقة عند الضغط على زر السهم/الخلف
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}