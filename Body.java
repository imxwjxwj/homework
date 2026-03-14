import java.util.Scanner;
public class Body {
    // 静态方法：计算BMI并输出结果
    public static void MassIndex(double weight, double height) {
        // 计算BMI公式：体重(kg) ÷ (身高(m) × 身高(m))
        double bmi = weight / (height * height);

        // 根据BMI范围输出对应提示
        if (bmi < 18.5) {
            System.out.println("Underweight: less than 18.5");
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            System.out.println("Normal: between 18.5 and 24.9");
        } else if (bmi >= 25 && bmi <= 29.9) {
            System.out.println("Overweight: between 25 and 29.9");
        } else {
            System.out.println("Obesity: 30 or greater");
        }
    }

    public static void main(String[] args) {
        // 创建Scanner对象获取用户输入
        Scanner scanner = new Scanner(System.in);

        // 读取体重(kg)
        System.out.print("Enter weight in kilograms: ");
        double weight = scanner.nextDouble();

        // 读取身高(m)
        System.out.print("Enter height in meters: ");
        double height = scanner.nextDouble();

        // 调用静态方法计算并输出BMI结果
        MassIndex(weight, height);

        // 关闭Scanner
        scanner.close();
    }
}