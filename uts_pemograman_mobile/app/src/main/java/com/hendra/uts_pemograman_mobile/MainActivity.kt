import 'package:flutter/material.dart';

void main() {
    runApp(const MyApp());
}

class MyApp extends StatelessWidget {
    const MyApp({super.key});

    @override
    Widget build(BuildContext context) {
        return MaterialApp(
            debugShowCheckedModeBanner: false,
        title: 'UTS Mobile Programming',
        home: const ProfilePage(),
        );
    }
}

class ProfilePage extends StatelessWidget {
    const ProfilePage({super.key});

    @override
    Widget build(BuildContext context) {
        return Scaffold(
            appBar: AppBar(
                    title: const Text('UTS Mobile Programming'),
            centerTitle: true,
        ),
        body: Container(
        width: double.infinity,
        color: Colors.yellow,
        padding: const EdgeInsets.all(24.0),
        child: Column(
        mainAxisSize: MainAxisSize.min,
        mainAxisAlignment: MainAxisAlignment.center,
        children: const [
        CircleAvatar(
            radius: 60,
        backgroundImage: AssetImage('assets/foto_saya.jpg'),
        ),
        SizedBox(height: 24),
        Text(
            'Hendra Hermawan',
            style: TextStyle(
                    fontSize: 20,
        fontWeight: FontWeight.bold,
        color: Colors.blue,
        ),
        ),
        SizedBox(height: 8),
        Text(
            'NPM: 122005005',
            style: TextStyle(
                    fontSize: 18,
        color: Colors.blue,
        ),
        ),
        ],
        ),
        ),
        );
    }
}
