import type { Metadata } from 'next'

export const metadata: Metadata = {
  title: 'Travel Manager',
  description: 'Personal travel management service',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  )
}
