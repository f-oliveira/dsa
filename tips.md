# um teste
./mvnw -Dtest=MaxConsecutiveOnesTest test

# um método desse teste
./mvnw -Dtest=MaxConsecutiveOnesTest#exemploDoEnunciado test

# todos os testes de um pacote
./mvnw -Dtest=exercises.window.*Test test

# a suíte inteira
./mvnw test

# compilar e rodar um main
./mvnw -q compile
java -cp target/classes exercises.arrays_strings.TwoSum2

# ver se o teste compila, sem executar
./mvnw -q test-compile

# quando a compilação ficar estranha
./mvnw clean test

# stacktrace completo de um assert que falhou
./mvnw -Dtest=MaxConsecutiveOnesTest -DtrimStackTrace=false test
