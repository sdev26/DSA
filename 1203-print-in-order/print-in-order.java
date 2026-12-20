class Foo {
    private CountDownLatch countdownLatch1=new CountDownLatch(1);
    private CountDownLatch countdownLatch2=new CountDownLatch(1);    
    public Foo() {
        
    }

    public void first(Runnable printFirst) throws InterruptedException {
        
        // printFirst.run() outputs "first". Do not change or remove this line.
        printFirst.run();
        countdownLatch1.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        
        // printSecond.run() outputs "second". Do not change or remove this line.
        countdownLatch1.await();
        printSecond.run();
        countdownLatch2.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        
        // printThird.run() outputs "third". Do not change or remove this line.
        countdownLatch2.await();
        printThird.run();
    }
}