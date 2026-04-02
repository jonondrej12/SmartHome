package report;

public interface Visitable {

    void accept(ReportVisitor visitor);
}
