# Laboratorio: Servicio Web en Android - Retrofit

## 📱 Descripción del Proyecto

Aplicación Android con Jetpack Compose que consume un servicio web usando Retrofit para mostrar una lista de usuarios con funcionalidad de búsqueda.

## ✨ Características

- ✅ Listado de usuarios desde API REST (JSON Placeholder)
- ✅ Búsqueda de usuarios en tiempo real
- ✅ Estados de carga, éxito y error
- ✅ Interfaz moderna con Material Design 3
- ✅ Arquitectura limpia con ViewModel y Repository

## 🛠️ Tecnologías Utilizadas

- **Kotlin** - Lenguaje de programación
- **Jetpack Compose** - Framework de UI declarativa
- **Retrofit** - Cliente HTTP para Android
- **Coroutines** - Programación asíncrona
- **StateFlow** - Flujos de datos reactivos
- **Material Design 3** - Sistema de diseño moderno

## 📋 Estructura del Proyecto

```
app/src/main/java/com/tecsup/myapplication/
├── data/
│   ├── model/
│   │   └── User.kt                    # Modelo de datos del usuario
│   ├── remote/
│   │   └── ApiService.kt              # Interfaz de Retrofit
│   └── repository/
│       └── UserRepository.kt          # Repositorio de datos
├── viewmodel/
│   └── UserViewModel.kt               # Lógica de negocio y estado
├── screen/
│   └── UserListScreen.kt              # Pantalla principal
└── MainActivity.kt                     # Actividad principal
```

## 🚀 Instalación y Ejecución

1. Clonar o descargar el proyecto
2. Abrir en Android Studio
3. Sincronizar dependencias con Gradle
4. Compilar y ejecutar en un dispositivo o emulador

## 📦 Dependencias Principales

```kotlin
// Retrofit
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

// ViewModel Compose
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

// Compose
implementation(platform("androidx.compose:compose-bom:2024.09.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
```

## 🔧 Configuración

### Permisos Requeridos

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

### Configuración de Seguridad de Red

El proyecto incluye configuración para permitir conexiones HTTP:

```xml
<network-security-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="true">jsonplaceholder.typicode.com</domain>
    </domain-config>
</network-security-config>
```

## 📝 Objetivos del Laboratorio

1. ✅ Configurar dependencias en build.gradle
2. ✅ Crear el modelo de datos User
3. ✅ Crear ApiService con endpoints
4. ✅ Crear UserRepository que configure Retrofit
5. ✅ Crear UserViewModel para manejar estado y lógica
6. ✅ Crear UI con Compose (SearchBar, UserList, UserCard, ErrorMessage)

## 🎯 Funcionalidades Implementadas

### SearchBar
- Campo de texto con icono de búsqueda
- Botón para limpiar búsqueda
- Filtrado en tiempo real

### UserList
- LazyColumn para listas eficientes
- Padding y espaciado entre items

### UserCard
- Card con elevación
- Muestra nombre, email y teléfono
- Estilo Material Design 3

### ErrorMessage
- Pantalla de error con mensaje
- Botón para reintentar

### EmptySearchResult
- Mensaje cuando no hay resultados

## 📊 API Utilizada

- **URL Base**: https://jsonplaceholder.typicode.com/
- **Endpoint**: `/users`
- **Método**: GET
- **Respuesta**: Lista de usuarios en formato JSON

## 🏗️ Arquitectura

La aplicación sigue una arquitectura limpia con separación de responsabilidades:

- **Model**: Representa los datos
- **Repository**: Acceso a datos
- **ViewModel**: Lógica de negocio y estado
- **Screen/UI**: Interfaz de usuario

## 🔄 Estados de la UI

```kotlin
sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}
```

## 📸 Resultado Esperado

La aplicación muestra una lista de usuarios en cards con:
- Nombre del usuario
- Email
- Teléfono
- Funcionalidad de búsqueda
- Estados de carga y error

## 🎓 Desafíos Adicionales

1. **Filtro de búsqueda**: Implementado ✅
2. **Mejorar la presentación**: Usar Material Design 3 ✅
3. **Agregar más campos del JSON**: Extender el modelo User

## 📚 Referencias

- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [JSON Placeholder API](https://jsonplaceholder.typicode.com/)

## 👥 Autor

Desarrollado como parte del laboratorio de Servicios Web en Android.



