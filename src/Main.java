import java.util.Random;
import java.util.Scanner;
//jjjjm
public class Main {
    public static void main(String[] args) {

        String castle = "\uD83C\uDFF0";
        String monstr = "\uD83E\uDDDF\u200D";
        String bigMonstr = "\uD83D\uDC79";
        int sizeBoard = 5;

        Person person = new Person(sizeBoard);

        int step = 0;

        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }

        int countMonster = sizeBoard * sizeBoard - sizeBoard - 5;
        int countAddLives = 2;
        Random r = new Random();

        // для работы с большим количеством монстров воспользуемся массивом
        Monster[] arrMonster = new Monster[countMonster + 1];
        AddonLive[] arrAddLives = new AddonLive[countAddLives + 1];
        int count = 0;
        Monster test;

        while (count <= countMonster){
            if (r.nextBoolean()) {
                test = new Monster(sizeBoard);
            }else {
                test = new BigMonster(sizeBoard);
            }
            if (board[test.getY()][test.getX()].equals("  ")){
                board[test.getY()][test.getX()] = test.getImage();
                arrMonster[count] = test;
                count++;
            }
        }

        count = 0;

        while (count <= countAddLives){
            // Всегда инициализируем переменную plusLives
            AddonLive plusLives = new AddonLive(sizeBoard);

            if (board[plusLives.getY()][plusLives.getX()].equals("  ")){
                board[plusLives.getY()][plusLives.getX()] = plusLives.getImage();
                arrAddLives[count] = plusLives;
                count++;
            }
        }

        int castleX = r.nextInt(sizeBoard);
        int castleY = 0;

        board[castleY][castleX] = castle;

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: + или -)");

        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();
        System.out.println("Ваш ответ:\t" + answer);

        switch (answer) {
            case "+" -> {
                System.out.println("Выбери сложность игры(от 1 до 5):");
                int difficultGame = sc.nextInt();
                System.out.println("Выбранная сложность:\t" + difficultGame);
                person.live = 11 - difficultGame;
                while (true) {
                    board[person.getY() - 1][person.getX() - 1] = person.getImage();
                    outputBoard(board, person.getLive());
                    System.out.println("(Ось Y повышается в направлении вниз) Введите куда будет ходить персонаж(ход возможен только по вертикали и горизонтали на одну клетку;" +
                            "\nКоординаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + ")).");
                    int x = sc.nextInt();
                    int y = sc.nextInt();

                    // проверка
                    if (person.moveCorrect(x, y)) {
                        String next = board[y - 1][x - 1];
                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  ";
                            if(person.getLive() != 0) {
                                person.move(x, y);
                            }
                            else{
                                System.out.println("(Каждый ход тратит одну жизнь) Ваши жизни исчерпаны. Конец игры!");
                                break;
                            }
                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);
                            person.downLive();
                        } else if (next.equals(castle)) {
                            System.out.println("Вы прошли игру!");
                            break;
                        } else if (next.equals(monstr) || next.equals(bigMonstr)){
                            for (Monster monster : arrMonster) {
                                if (monster.conflictPerson(x, y)) {
                                    if (monster.taskMonster(difficultGame)) {
                                        board[person.getY() - 1][person.getX() - 1] = "  ";
                                        if(person.getLive() != 0) {
                                            person.move(x, y);
                                        }
                                        else{
                                            System.out.println("(Бой нельзя начинать без жизней) Ваши жизни исчерпаны. Конец игры!");
                                            break;
                                        }
                                        person.setLive(person.getLive() + 1);
                                    } else {
                                        person.setLive(person.getLive() - difficultGame);
                                    }
                                    break;
                                }
                            }
                        }
                        else{
                            int proverka = 0;
                            // Ищем соответствующий AddonLive в массиве
                            for (AddonLive addon : arrAddLives) {
                                if (addon != null && addon.conflictPerson(x, y)) {
                                    person.setLive(addon.getNewLive(person.getLive()));
                                    board[person.getY() - 1][person.getX() - 1] = "  ";
                                    if(person.getLive() != 0) {
                                        person.move(x, y);
                                    }
                                    else{
                                        System.out.println("(Нельзя восполнять жизни при их отсутсвии) Ваши жизни исчерпаны. Конец игры!");
                                        proverka = 1;
                                        break;
                                    }
                                    break;
                                }
                            }
                            if(proverka == 1){
                                break;
                            }
                        }
                    } else {
                        System.out.println("Неккоректный ход");
                    }
                }
            }
            case "-" -> System.out.println("Жаль, приходи еще!");
            default -> System.out.println("Данные введены неккоректно");
        }
    }

    static void outputBoard(String[][] board, int live) {
        String leftBlock = "| ";
        String rightBlock = "|";
        String wall = "+ —— + —— + —— + —— + —— +";

        for (String[] raw : board) {
            System.out.println(wall);
            for (String col : raw) {
                System.out.print(leftBlock + col + " ");
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);

        System.out.println("Количество жизней:\t" + live + "\n");
    }
}