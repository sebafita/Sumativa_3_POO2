
public abstract class DiscountDecorator implements DiscountComponent {
    protected final DiscountComponent wrappee;

    protected DiscountDecorator(DiscountComponent wrappee) {
        this.wrappee = wrappee;
    }
}