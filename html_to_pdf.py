from playwright.sync_api import sync_playwright

def convert_html_to_pdf():
    with sync_playwright() as p:
        browser = p.chromium.launch()
        page = browser.new_page()
        
        # Load the HTML file
        html_path = 'd:/New folder (2)/CascadeProjects/NammaSkillAI/technical_report_v2.html'.replace('\\', '/')
        page.goto(f"file:///{html_path}")
        
        # Wait for the page to load
        page.wait_for_load_state('networkidle')
        
        # Generate PDF with proper page breaks
        page.pdf(
            path="NammaSkillAI_Technical_Report.pdf",
            format="A4",
            print_background=True,
            margin={
                "top": "1cm",
                "bottom": "1cm",
                "left": "1cm",
                "right": "1cm"
            }
        )
        
        browser.close()
        print("PDF generated successfully: NammaSkillAI_Technical_Report.pdf")

if __name__ == "__main__":
    convert_html_to_pdf()
